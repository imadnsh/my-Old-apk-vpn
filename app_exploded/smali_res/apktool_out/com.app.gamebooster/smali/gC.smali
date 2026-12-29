.class public abstract LgC;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lhf1;

.field public static final b:Lhf1;

.field public static final c:Lhf1;

.field public static final d:Lhf1;

.field public static final e:Lhf1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lhf1;

    const-string v1, "provider"

    invoke-direct {v0, v1}, Lhf1;-><init>(Ljava/lang/String;)V

    sput-object v0, LgC;->a:Lhf1;

    new-instance v0, Lhf1;

    invoke-direct {v0, v1}, Lhf1;-><init>(Ljava/lang/String;)V

    sput-object v0, LgC;->b:Lhf1;

    new-instance v0, Lhf1;

    const-string v1, "compositionLocalMap"

    invoke-direct {v0, v1}, Lhf1;-><init>(Ljava/lang/String;)V

    sput-object v0, LgC;->c:Lhf1;

    new-instance v0, Lhf1;

    const-string v1, "providers"

    invoke-direct {v0, v1}, Lhf1;-><init>(Ljava/lang/String;)V

    sput-object v0, LgC;->d:Lhf1;

    new-instance v0, Lhf1;

    const-string v1, "reference"

    invoke-direct {v0, v1}, Lhf1;-><init>(Ljava/lang/String;)V

    sput-object v0, LgC;->e:Lhf1;

    return-void
.end method

.method public static final a(Ljava/lang/String;)V
    .locals 3

    new-instance v0, Landroidx/compose/runtime/ComposeRuntimeError;

    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    invoke-static {v1, p0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Landroidx/compose/runtime/ComposeRuntimeError;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final b(Ljava/lang/String;)Ljava/lang/Void;
    .locals 3

    new-instance v0, Landroidx/compose/runtime/ComposeRuntimeError;

    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    invoke-static {v1, p0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Landroidx/compose/runtime/ComposeRuntimeError;-><init>(Ljava/lang/String;)V

    throw v0
.end method
