.class public final LNc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:Lh11;

.field public final synthetic k:Lo10;

.field public final synthetic l:LP30;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LwB;


# direct methods
.method public constructor <init>(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;I)V
    .locals 0

    iput-boolean p1, p0, LNc;->i:Z

    iput-object p2, p0, LNc;->j:Lh11;

    iput-object p3, p0, LNc;->k:Lo10;

    iput-object p4, p0, LNc;->l:LP30;

    iput-object p5, p0, LNc;->m:Ljava/lang/String;

    iput-object p6, p0, LNc;->n:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const p1, 0x180007

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-boolean v0, p0, LNc;->i:Z

    iget-object v1, p0, LNc;->j:Lh11;

    iget-object v2, p0, LNc;->k:Lo10;

    iget-object v3, p0, LNc;->l:LP30;

    iget-object v4, p0, LNc;->m:Ljava/lang/String;

    iget-object v5, p0, LNc;->n:LwB;

    invoke-static/range {v0 .. v7}, Lsh0;->b(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
