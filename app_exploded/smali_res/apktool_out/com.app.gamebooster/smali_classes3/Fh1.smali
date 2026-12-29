.class public final LFh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LB82;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lh11;

.field public final synthetic l:Z

.field public final synthetic m:LF92;

.field public final synthetic n:Lkotlin/jvm/functions/Function2;

.field public final synthetic o:Lkotlin/jvm/functions/Function2;

.field public final synthetic p:Lkotlin/jvm/functions/Function2;

.field public final synthetic q:Z

.field public final synthetic r:LPp2;

.field public final synthetic s:LDG0;

.field public final synthetic t:LdG0;

.field public final synthetic u:Z

.field public final synthetic v:I

.field public final synthetic w:I

.field public final synthetic x:LAS1;

.field public final synthetic y:LF72;

.field public final synthetic z:I


# direct methods
.method public constructor <init>(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLPp2;LDG0;LdG0;ZIILAS1;LF72;I)V
    .locals 0

    iput-object p1, p0, LFh1;->i:LB82;

    iput-object p2, p0, LFh1;->j:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LFh1;->k:Lh11;

    iput-boolean p4, p0, LFh1;->l:Z

    iput-object p5, p0, LFh1;->m:LF92;

    iput-object p6, p0, LFh1;->n:Lkotlin/jvm/functions/Function2;

    iput-object p7, p0, LFh1;->o:Lkotlin/jvm/functions/Function2;

    iput-object p8, p0, LFh1;->p:Lkotlin/jvm/functions/Function2;

    iput-boolean p9, p0, LFh1;->q:Z

    iput-object p10, p0, LFh1;->r:LPp2;

    iput-object p11, p0, LFh1;->s:LDG0;

    iput-object p12, p0, LFh1;->t:LdG0;

    iput-boolean p13, p0, LFh1;->u:Z

    iput p14, p0, LFh1;->v:I

    iput p15, p0, LFh1;->w:I

    move-object/from16 p1, p16

    iput-object p1, p0, LFh1;->x:LAS1;

    move-object/from16 p1, p17

    iput-object p1, p0, LFh1;->y:LF72;

    move/from16 p1, p18

    iput p1, p0, LFh1;->z:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v18, p1

    check-cast v18, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, LFh1;->z:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v19

    iget-object v1, v0, LFh1;->i:LB82;

    iget-object v2, v0, LFh1;->j:Lkotlin/jvm/functions/Function1;

    iget-object v3, v0, LFh1;->k:Lh11;

    iget-boolean v4, v0, LFh1;->l:Z

    iget-object v5, v0, LFh1;->m:LF92;

    iget-object v6, v0, LFh1;->n:Lkotlin/jvm/functions/Function2;

    iget-object v7, v0, LFh1;->o:Lkotlin/jvm/functions/Function2;

    iget-object v8, v0, LFh1;->p:Lkotlin/jvm/functions/Function2;

    iget-boolean v9, v0, LFh1;->q:Z

    iget-object v10, v0, LFh1;->r:LPp2;

    iget-object v11, v0, LFh1;->s:LDG0;

    iget-object v12, v0, LFh1;->t:LdG0;

    iget-boolean v13, v0, LFh1;->u:Z

    iget v14, v0, LFh1;->v:I

    iget v15, v0, LFh1;->w:I

    move-object/from16 v16, v1

    iget-object v1, v0, LFh1;->x:LAS1;

    move-object/from16 v17, v1

    iget-object v1, v0, LFh1;->y:LF72;

    move-object/from16 v20, v17

    move-object/from16 v17, v1

    move-object/from16 v1, v16

    move-object/from16 v16, v20

    invoke-static/range {v1 .. v19}, LIh1;->a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLPp2;LDG0;LdG0;ZIILAS1;LF72;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
