.class public final LCl1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYE1;


# direct methods
.method public constructor <init>(LYE1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LCl1;->i:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lorg/json/JSONObject;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LfS0;->Companion:LfS0$a;

    const-string v1, "log_level"

    invoke-static {v1, p1}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LfS0$a;->a(Ljava/lang/String;)LfS0;

    move-result-object p1

    new-instance v0, LGG1;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, p1, v3, v1, v2}, LGG1;-><init>(LfS0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object p1, p0, LCl1;->i:LYE1;

    iput-object v0, p1, LYE1;->a:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
