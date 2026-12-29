.class public final LQK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:Ljava/lang/Long;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lgt;

.field public final synthetic m:LwB;

.field public final synthetic n:LwB;

.field public final synthetic o:LSK;

.field public final synthetic p:LMK;

.field public final synthetic q:Ljava/util/Locale;

.field public final synthetic r:LTK;

.field public final synthetic s:I

.field public final synthetic t:I


# direct methods
.method public constructor <init>(Lh11;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LwB;LwB;LSK;LMK;Ljava/util/Locale;LTK;II)V
    .locals 0

    iput-object p1, p0, LQK;->i:Lh11;

    iput-object p2, p0, LQK;->j:Ljava/lang/Long;

    iput-object p3, p0, LQK;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LQK;->l:Lgt;

    iput-object p5, p0, LQK;->m:LwB;

    iput-object p6, p0, LQK;->n:LwB;

    iput-object p7, p0, LQK;->o:LSK;

    iput-object p8, p0, LQK;->p:LMK;

    iput-object p9, p0, LQK;->q:Ljava/util/Locale;

    iput-object p10, p0, LQK;->r:LTK;

    iput p11, p0, LQK;->s:I

    iput p12, p0, LQK;->t:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v10, p1

    check-cast v10, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LQK;->s:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v11

    iget p1, p0, LQK;->t:I

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v12

    iget-object v0, p0, LQK;->i:Lh11;

    iget-object v1, p0, LQK;->j:Ljava/lang/Long;

    iget-object v2, p0, LQK;->k:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, LQK;->l:Lgt;

    iget-object v4, p0, LQK;->m:LwB;

    iget-object v5, p0, LQK;->n:LwB;

    iget-object v6, p0, LQK;->o:LSK;

    iget-object v7, p0, LQK;->p:LMK;

    iget-object v8, p0, LQK;->q:Ljava/util/Locale;

    iget-object v9, p0, LQK;->r:LTK;

    invoke-static/range {v0 .. v12}, LRK;->b(Lh11;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LwB;LwB;LSK;LMK;Ljava/util/Locale;LTK;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
