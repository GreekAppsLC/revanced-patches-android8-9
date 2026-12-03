package app.revanced.patches.youtube.general.layoutupdates

import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.extensions.InstructionExtensions.instructions
import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patches.youtube.utils.compatibility.Constants.COMPATIBLE_PACKAGE
import app.revanced.patches.youtube.utils.extension.Constants.UTILS_PATH
import app.revanced.patches.youtube.utils.patch.PatchList.FREEZE_LAYOUT_UPDATES
import app.revanced.patches.youtube.utils.settings.ResourceUtils.addPreference
import app.revanced.patches.youtube.utils.settings.settingsPatch
import app.revanced.util.fingerprint.matchOrThrow
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

private const val EXTENSION_CLASS_DESCRIPTOR =
    "$UTILS_PATH/FreezeLayoutUpdatesPatch;"

@Suppress("unused")
val freezeLayoutUpdatesPatch = bytecodePatch(
    name = FREEZE_LAYOUT_UPDATES.title,
    description = FREEZE_LAYOUT_UPDATES.summary,
) {
    compatibleWith(COMPATIBLE_PACKAGE)

    dependsOn(settingsPatch)

    execute {
        val configClass = proxy(configFlushFingerprint.matchOrThrow().classDef).mutableClass

        configClass.methods.forEach { method ->
            val putStringIndices = method.instructions.mapIndexedNotNull { index, instruction ->
                if (instruction.opcode != Opcode.INVOKE_INTERFACE) return@mapIndexedNotNull null
                val reference = (instruction as? FiveRegisterInstruction)
                    ?.let { (it as? com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction)?.reference as? MethodReference }
                    ?: return@mapIndexedNotNull null

                if (
                    reference.definingClass == "Landroid/content/SharedPreferences\$Editor;" &&
                    reference.name == "putString" &&
                    reference.parameterTypes == listOf("Ljava/lang/String;", "Ljava/lang/String;")
                ) {
                    index
                } else {
                    null
                }
            }

            // Iterate in reverse so inserting instructions doesn't shift earlier indices
            putStringIndices.asReversed().forEach { index ->
                val invokeInstruction = method.instructions[index] as FiveRegisterInstruction
                val keyRegister = invokeInstruction.registerD
                val valueRegister = invokeInstruction.registerE

                method.addInstructions(
                    index,
                    """
                        invoke-static {v$keyRegister, v$valueRegister}, $EXTENSION_CLASS_DESCRIPTOR->filterConfigValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                        move-result-object v$valueRegister
                    """
                )
            }
        }

        addPreference(
            arrayOf(
                "PREFERENCE_SCREEN: SPOOFING",
                "SETTINGS: FREEZE_LAYOUT_UPDATES"
            ),
            FREEZE_LAYOUT_UPDATES
        )
    }
}