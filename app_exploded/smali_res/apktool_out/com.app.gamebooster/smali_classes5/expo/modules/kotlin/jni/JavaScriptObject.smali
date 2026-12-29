.class public Lexpo/modules/kotlin/jni/JavaScriptObject;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/jni/Destructible;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0006\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0017\u0018\u00002\u00020\u0001:\u00017B\u0011\u0008\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 \u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0016\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u000eH\u0086 \u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0086 \u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0086 \u00a2\u0006\u0004\u0008\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0008H\u0082 \u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ \u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001cH\u0082 \u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0082 \u00a2\u0006\u0004\u0008\u001f\u0010 J\"\u0010!\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0082 \u00a2\u0006\u0004\u0008!\u0010\"J\"\u0010#\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0000H\u0082 \u00a2\u0006\u0004\u0008#\u0010$J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008%\u0010&J(\u0010(\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00082\u0006\u0010\'\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008(\u0010)J(\u0010*\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\'\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008*\u0010+J*\u0010,\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\'\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008,\u0010-J*\u0010.\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\'\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008.\u0010/J*\u00100\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00002\u0006\u0010\'\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u00080\u00101J\u0018\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u000202H\u0082 \u00a2\u0006\u0004\u00084\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00106\u00a8\u00068"
    }
    d2 = {
        "Lexpo/modules/kotlin/jni/JavaScriptObject;",
        "Lexpo/modules/kotlin/jni/Destructible;",
        "Lcom/facebook/jni/HybridData;",
        "mHybridData",
        "<init>",
        "(Lcom/facebook/jni/HybridData;)V",
        "",
        "name",
        "",
        "hasProperty",
        "(Ljava/lang/String;)Z",
        "Lexpo/modules/kotlin/jni/JavaScriptValue;",
        "getProperty",
        "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;",
        "",
        "getPropertyNames",
        "()[Ljava/lang/String;",
        "Lexpo/modules/kotlin/jni/JavaScriptWeakObject;",
        "createWeak",
        "()Lexpo/modules/kotlin/jni/JavaScriptWeakObject;",
        "",
        "size",
        "LTi2;",
        "setExternalMemoryPressure",
        "(I)V",
        "value",
        "setBoolProperty",
        "(Ljava/lang/String;Z)V",
        "",
        "setDoubleProperty",
        "(Ljava/lang/String;D)V",
        "setStringProperty",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "setJSValueProperty",
        "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptValue;)V",
        "setJSObjectProperty",
        "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptObject;)V",
        "unsetProperty",
        "(Ljava/lang/String;)V",
        "options",
        "defineBoolProperty",
        "(Ljava/lang/String;ZI)V",
        "defineDoubleProperty",
        "(Ljava/lang/String;DI)V",
        "defineStringProperty",
        "(Ljava/lang/String;Ljava/lang/String;I)V",
        "defineJSValueProperty",
        "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptValue;I)V",
        "defineJSObjectProperty",
        "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptObject;I)V",
        "Lexpo/modules/kotlin/jni/JNIFunctionBody;",
        "deallocator",
        "defineNativeDeallocator",
        "(Lexpo/modules/kotlin/jni/JNIFunctionBody;)V",
        "Lcom/facebook/jni/HybridData;",
        "xA0",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final mHybridData:Lcom/facebook/jni/HybridData;


# direct methods
.method public constructor <init>(Lcom/facebook/jni/HybridData;)V
    .locals 1

    const-string v0, "mHybridData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lexpo/modules/kotlin/jni/JavaScriptObject;->mHybridData:Lcom/facebook/jni/HybridData;

    return-void
.end method

.method private final native defineBoolProperty(Ljava/lang/String;ZI)V
.end method

.method private final native defineDoubleProperty(Ljava/lang/String;DI)V
.end method

.method private final native defineJSObjectProperty(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptObject;I)V
.end method

.method private final native defineJSValueProperty(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptValue;I)V
.end method

.method private final native defineNativeDeallocator(Lexpo/modules/kotlin/jni/JNIFunctionBody;)V
.end method

.method private final native defineStringProperty(Ljava/lang/String;Ljava/lang/String;I)V
.end method

.method public static e(ILexpo/modules/kotlin/jni/JavaScriptObject;)V
    .locals 4

    int-to-double v0, p0

    const/4 p0, 0x0

    :goto_0
    sget-object v2, Lq00;->a:Lq00;

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxA0;

    iget v2, v2, LxA0;->a:I

    or-int/2addr p0, v2

    goto :goto_0

    :cond_0
    const-string v2, "__expo_shared_object_id__"

    invoke-direct {p1, v2, v0, v1, p0}, Lexpo/modules/kotlin/jni/JavaScriptObject;->defineDoubleProperty(Ljava/lang/String;DI)V

    return-void
.end method

.method public static f(Lexpo/modules/kotlin/jni/JavaScriptObject;)V
    .locals 3

    const/4 v0, 0x0

    :goto_0
    sget-object v1, Lq00;->a:Lq00;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LxA0;

    iget v1, v1, LxA0;->a:I

    or-int/2addr v0, v1

    goto :goto_0

    :cond_0
    const-string v1, "nativeRefType"

    const/4 v2, 0x0

    invoke-direct {p0, v1, v2, v0}, Lexpo/modules/kotlin/jni/JavaScriptObject;->defineStringProperty(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method private final native setBoolProperty(Ljava/lang/String;Z)V
.end method

.method private final native setDoubleProperty(Ljava/lang/String;D)V
.end method

.method private final native setJSObjectProperty(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptObject;)V
.end method

.method private final native setJSValueProperty(Ljava/lang/String;Lexpo/modules/kotlin/jni/JavaScriptValue;)V
.end method

.method private final native setStringProperty(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method private final native unsetProperty(Ljava/lang/String;)V
.end method


# virtual methods
.method public final b(LV9;)V
    .locals 2

    new-instance v0, Lm;

    const/16 v1, 0x1c

    invoke-direct {v0, p1, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p0, v0}, Lexpo/modules/kotlin/jni/JavaScriptObject;->defineNativeDeallocator(Lexpo/modules/kotlin/jni/JNIFunctionBody;)V

    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, Lexpo/modules/kotlin/jni/JavaScriptObject;->mHybridData:Lcom/facebook/jni/HybridData;

    invoke-virtual {v0}, Lcom/facebook/jni/HybridData;->resetNative()V

    return-void
.end method

.method public final native createWeak()Lexpo/modules/kotlin/jni/JavaScriptWeakObject;
.end method

.method public final finalize()V
    .locals 0

    invoke-virtual {p0}, Lexpo/modules/kotlin/jni/JavaScriptObject;->c()V

    return-void
.end method

.method public final native getProperty(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;
.end method

.method public final native getPropertyNames()[Ljava/lang/String;
.end method

.method public final native hasProperty(Ljava/lang/String;)Z
.end method

.method public final native setExternalMemoryPressure(I)V
.end method
