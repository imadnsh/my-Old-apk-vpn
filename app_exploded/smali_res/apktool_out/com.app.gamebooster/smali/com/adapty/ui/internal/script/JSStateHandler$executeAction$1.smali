.class final Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.script.JSStateHandler"
    f = "JSStateHandler.kt"
    l = {
        0xb5,
        0xb6
    }
    m = "executeAction"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSStateHandler;->executeAction(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;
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
.field L$0:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSStateHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/JSStateHandler;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->this$0:Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->this$0:Lcom/adapty/ui/internal/script/JSStateHandler;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/ui/internal/script/JSStateHandler;->executeAction(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
