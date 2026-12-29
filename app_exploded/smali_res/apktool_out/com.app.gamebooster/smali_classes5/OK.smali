.class public final LOK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Ljava/lang/Long;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lgt;

.field public final synthetic l:LBx0;

.field public final synthetic m:LbL;

.field public final synthetic n:LjP1;

.field public final synthetic o:LTK;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V
    .locals 0

    iput-object p1, p0, LOK;->i:Ljava/lang/Long;

    iput-object p2, p0, LOK;->j:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LOK;->k:Lgt;

    iput-object p4, p0, LOK;->l:LBx0;

    iput-object p5, p0, LOK;->m:LbL;

    iput-object p6, p0, LOK;->n:LjP1;

    iput-object p7, p0, LOK;->o:LTK;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, LOK;->i:Ljava/lang/Long;

    iget-object v1, p0, LOK;->j:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, LOK;->k:Lgt;

    iget-object v3, p0, LOK;->l:LBx0;

    iget-object v4, p0, LOK;->m:LbL;

    iget-object v5, p0, LOK;->n:LjP1;

    iget-object v6, p0, LOK;->o:LTK;

    invoke-static/range {v0 .. v8}, LRK;->a(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
