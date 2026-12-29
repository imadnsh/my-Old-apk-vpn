.class public final LGY;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LGY;->i:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lmp0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LPt0;

    const-string v0, "triggerId"

    iget-object v1, p0, LGY;->i:Ljava/lang/String;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "InAppMessagesManager.onTriggerConditionChanged()"

    const/4 v2, 0x0

    invoke-static {v0, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, LPt0;->F(Ljava/util/Collection;Z)V

    new-instance v0, Lbu0;

    invoke-direct {v0, p1, v2}, Lbu0;-><init>(LPt0;LyF;)V

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
