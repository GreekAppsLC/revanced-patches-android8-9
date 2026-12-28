package app.revanced.patches.youtube.utils.request

import app.revanced.util.fingerprint.legacyFingerprint
import app.revanced.util.getReference
import app.revanced.util.indexOfFirstInstruction
import app.revanced.util.or
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

internal val buildRequestFingerprint = legacyFingerprint(
    name = "buildRequestFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    returnType = "Lorg/chromium/net/UrlRequest",
    customFingerprint = { method, _ ->
        method.implementation != null &&
            !method.definingClass.startsWith("Lorg/") &&
            indexOfNewUrlRequestBuilderInstruction(method) >= 0 &&
            (indexOfEntrySetInstruction(method) >= 0 ||
                (method.parameters.size > 1 && method.parameters[1].type == "Ljava/util/Map;"))
    }
)

internal fun indexOfNewUrlRequestBuilderInstruction(method: Method) =
    method.indexOfFirstInstruction {
        opcode == Opcode.INVOKE_VIRTUAL &&
            getReference<MethodReference>()?.let { ref ->
                ref.name == "newUrlRequestBuilder" &&
                    ref.parameterTypes.size == 3 &&
                    ref.parameterTypes[0].toString() == "Ljava/lang/String;" &&
                    ref.parameterTypes[1].toString() == "Lorg/chromium/net/UrlRequest\$Callback;" &&
                    ref.parameterTypes[2].toString() == "Ljava/util/concurrent/Executor;"
            } == true
    }

internal fun indexOfEntrySetInstruction(method: Method) =
    method.indexOfFirstInstruction {
        opcode == Opcode.INVOKE_INTERFACE &&
            getReference<MethodReference>().toString() == "Ljava/util/Map;->entrySet()Ljava/util/Set;"
    }