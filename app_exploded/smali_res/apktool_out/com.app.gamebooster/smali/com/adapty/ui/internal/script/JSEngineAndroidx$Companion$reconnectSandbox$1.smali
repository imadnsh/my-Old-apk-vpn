.class final Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.script.JSEngineAndroidx$Companion"
    f = "JSEngineAndroidx.kt"
    l = {
        0x13c,
        0x3a
    }
    m = "reconnectSandbox"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;->reconnectSandbox(Landroid/content/Context;JLyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field J$0:J

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    invoke-virtual {p1, v0, v1, v2, p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;->reconnectSandbox(Landroid/content/Context;JLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
