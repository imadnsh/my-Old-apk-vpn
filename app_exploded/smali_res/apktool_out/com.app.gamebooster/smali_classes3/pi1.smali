.class public final synthetic Lpi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:LXi1;

.field public final synthetic c:Ljj1;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Lte0;

.field public final synthetic h:Lte0;

.field public final synthetic i:Lte0;

.field public final synthetic j:Lte0;

.field public final synthetic k:Lte0;

.field public final synthetic l:Lte0;

.field public final synthetic m:Lkotlin/jvm/functions/Function1;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;

.field public final synthetic o:Lte0;

.field public final synthetic p:Lte0;

.field public final synthetic q:Lte0;

.field public final synthetic r:Lte0;


# direct methods
.method public synthetic constructor <init>(Lh11;LXi1;Ljj1;IILkotlin/jvm/functions/Function2;Lte0;Lte0;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;Lte0;Lte0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpi1;->a:Lh11;

    iput-object p2, p0, Lpi1;->b:LXi1;

    iput-object p3, p0, Lpi1;->c:Ljj1;

    iput p4, p0, Lpi1;->d:I

    iput p5, p0, Lpi1;->e:I

    iput-object p6, p0, Lpi1;->f:Lkotlin/jvm/functions/Function2;

    iput-object p7, p0, Lpi1;->g:Lte0;

    iput-object p8, p0, Lpi1;->h:Lte0;

    iput-object p9, p0, Lpi1;->i:Lte0;

    iput-object p10, p0, Lpi1;->j:Lte0;

    iput-object p11, p0, Lpi1;->k:Lte0;

    iput-object p12, p0, Lpi1;->l:Lte0;

    iput-object p13, p0, Lpi1;->m:Lkotlin/jvm/functions/Function1;

    iput-object p14, p0, Lpi1;->n:Lkotlin/jvm/functions/Function1;

    iput-object p15, p0, Lpi1;->o:Lte0;

    move-object/from16 p1, p16

    iput-object p1, p0, Lpi1;->p:Lte0;

    move-object/from16 p1, p17

    iput-object p1, p0, Lpi1;->q:Lte0;

    move-object/from16 p1, p18

    iput-object p1, p0, Lpi1;->r:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v19, p1

    check-cast v19, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v20

    iget-object v1, v0, Lpi1;->a:Lh11;

    iget-object v2, v0, Lpi1;->b:LXi1;

    iget-object v3, v0, Lpi1;->c:Ljj1;

    iget v4, v0, Lpi1;->d:I

    iget v5, v0, Lpi1;->e:I

    iget-object v6, v0, Lpi1;->f:Lkotlin/jvm/functions/Function2;

    iget-object v7, v0, Lpi1;->g:Lte0;

    iget-object v8, v0, Lpi1;->h:Lte0;

    iget-object v9, v0, Lpi1;->i:Lte0;

    iget-object v10, v0, Lpi1;->j:Lte0;

    iget-object v11, v0, Lpi1;->k:Lte0;

    iget-object v12, v0, Lpi1;->l:Lte0;

    iget-object v13, v0, Lpi1;->m:Lkotlin/jvm/functions/Function1;

    iget-object v14, v0, Lpi1;->n:Lkotlin/jvm/functions/Function1;

    iget-object v15, v0, Lpi1;->o:Lte0;

    move-object/from16 v16, v1

    iget-object v1, v0, Lpi1;->p:Lte0;

    move-object/from16 v17, v1

    iget-object v1, v0, Lpi1;->q:Lte0;

    move-object/from16 v18, v1

    iget-object v1, v0, Lpi1;->r:Lte0;

    move-object/from16 v21, v18

    move-object/from16 v18, v1

    move-object/from16 v1, v16

    move-object/from16 v16, v17

    move-object/from16 v17, v21

    invoke-static/range {v1 .. v20}, LFB1;->J(Lh11;LXi1;Ljj1;IILkotlin/jvm/functions/Function2;Lte0;Lte0;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;Lte0;Lte0;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
