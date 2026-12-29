.class public abstract LjC1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR71;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, LjC1;->a:Lv42;

    return-void
.end method

.method public static final a(LiC1;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 2

    :try_start_0
    invoke-static {}, LjC1;->getBackingMapField()Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lcom/facebook/react/bridge/ReadableMap;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unable to access internal_backingMap via reflection"

    invoke-direct {v0, v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static final getBackingMapField()Ljava/lang/reflect/Field;
    .locals 2

    sget-object v0, LjC1;->a:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/reflect/Field;

    return-object v0
.end method
