.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
    }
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
.field final synthetic $currentMs:J

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $state:Lxb2;

.field final synthetic $timeDialogOpen$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxb2;LV31;Lkotlin/jvm/functions/Function1;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxb2;",
            "LV31;",
            "Lkotlin/jvm/functions/Function1;",
            "J)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$state:Lxb2;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$timeDialogOpen$delegate:LV31;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$currentMs:J

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object v1, v8

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object v1, LMz;->a:LD02;

    .line 5
    move-object v2, v8

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 6
    check-cast v1, LKz;

    .line 7
    iget-wide v1, v1, LKz;->p:J

    const/16 v3, 0x10

    int-to-float v3, v3

    .line 8
    invoke-static {v3}, LTJ1;->a(F)LSJ1;

    move-result-object v4

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v1, v2, v4}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v1

    .line 9
    invoke-static {v1, v3}, LH02;->H(Lh11;F)Lh11;

    move-result-object v1

    .line 10
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$state:Lxb2;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$timeDialogOpen$delegate:LV31;

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v14, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->$currentMs:J

    .line 11
    sget-object v2, LyV0;->b:LDn;

    const/4 v3, 0x0

    .line 12
    invoke-static {v3, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    .line 13
    invoke-static {v8}, Lrh0;->y(LXB;)I

    move-result v3

    .line 14
    move-object v9, v8

    check-cast v9, LfC;

    .line 15
    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v4

    .line 16
    invoke-static {v8, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    .line 17
    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    sget-object v10, LTB;->b:LQC;

    .line 19
    invoke-virtual {v9}, LfC;->c0()V

    .line 20
    iget-boolean v5, v9, LfC;->S:Z

    if-eqz v5, :cond_2

    .line 21
    invoke-virtual {v9, v10}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 22
    :cond_2
    invoke-virtual {v9}, LfC;->m0()V

    .line 23
    :goto_1
    sget-object v5, LTB;->f:LAb;

    .line 24
    invoke-static {v8, v2, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 25
    sget-object v2, LTB;->e:LAb;

    .line 26
    invoke-static {v8, v4, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 27
    sget-object v4, LTB;->g:LAb;

    .line 28
    iget-boolean v6, v9, LfC;->S:Z

    if-nez v6, :cond_3

    .line 29
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 30
    :cond_3
    invoke-static {v3, v9, v3, v4}, LLz;->s(ILfC;ILAb;)V

    .line 31
    :cond_4
    sget-object v0, LTB;->d:LAb;

    .line 32
    invoke-static {v8, v1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v1, 0x8

    int-to-float v1, v1

    .line 33
    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    .line 34
    sget-object v3, LyV0;->n:LBn;

    const/4 v6, 0x6

    .line 35
    invoke-static {v1, v3, v8, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    .line 36
    invoke-static {v8}, Lrh0;->y(LXB;)I

    move-result v3

    .line 37
    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v6

    move-object/from16 v16, v11

    .line 38
    invoke-static {v8, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v11

    .line 39
    invoke-virtual {v9}, LfC;->c0()V

    move-object/from16 v17, v12

    .line 40
    iget-boolean v12, v9, LfC;->S:Z

    if-eqz v12, :cond_5

    .line 41
    invoke-virtual {v9, v10}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 42
    :cond_5
    invoke-virtual {v9}, LfC;->m0()V

    .line 43
    :goto_2
    invoke-static {v8, v1, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 44
    invoke-static {v8, v6, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 45
    iget-boolean v1, v9, LfC;->S:Z

    if-nez v1, :cond_6

    .line 46
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    .line 47
    :cond_6
    invoke-static {v3, v9, v3, v4}, LLz;->s(ILfC;ILAb;)V

    .line 48
    :cond_7
    invoke-static {v8, v11, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object v1, v4

    const/4 v4, 0x0

    const/16 v6, 0x8

    move-object v3, v2

    const/4 v2, 0x0

    move-object v11, v3

    const/4 v3, 0x0

    move-object v12, v8

    move-object v8, v5

    move-object v5, v12

    move-object v12, v1

    move-wide/from16 v18, v14

    move-object/from16 v1, v17

    const/4 v14, 0x6

    .line 49
    invoke-static/range {v1 .. v6}, Lvb2;->g(Lxb2;Lh11;LXa2;ILXB;I)V

    .line 50
    sget-object v1, LLh;->b:LU81;

    const/high16 v2, 0x3f800000    # 1.0f

    .line 51
    invoke-static {v7, v2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    .line 52
    sget-object v3, LyV0;->k:LCn;

    .line 53
    invoke-static {v1, v3, v5, v14}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v1

    .line 54
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v3

    .line 55
    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v4

    .line 56
    invoke-static {v5, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 57
    invoke-virtual {v9}, LfC;->c0()V

    .line 58
    iget-boolean v6, v9, LfC;->S:Z

    if-eqz v6, :cond_8

    .line 59
    invoke-virtual {v9, v10}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 60
    :cond_8
    invoke-virtual {v9}, LfC;->m0()V

    .line 61
    :goto_3
    invoke-static {v5, v1, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 62
    invoke-static {v5, v4, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 63
    iget-boolean v1, v9, LfC;->S:Z

    if-nez v1, :cond_9

    .line 64
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    .line 65
    :cond_9
    invoke-static {v3, v9, v3, v12}, LLz;->s(ILfC;ILAb;)V

    .line 66
    :cond_a
    invoke-static {v5, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 67
    invoke-virtual {v9, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    .line 68
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_b

    .line 69
    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_c

    .line 70
    :cond_b
    new-instance v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$1$1;

    invoke-direct {v1, v13}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$1$1;-><init>(LV31;)V

    .line 71
    invoke-virtual {v9, v1}, LfC;->j0(Ljava/lang/Object;)V

    .line 72
    :cond_c
    check-cast v1, Lte0;

    sget-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->getLambda-3$adapty_ui_release()LHe0;

    move-result-object v7

    move-object v2, v9

    const/high16 v9, 0x30000000

    const/16 v10, 0x1fe

    move-object v3, v2

    const/4 v2, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    move-object v6, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v8, v6

    const/4 v6, 0x0

    move-object v14, v8

    move-object/from16 v8, p1

    .line 73
    invoke-static/range {v1 .. v10}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    .line 74
    new-instance v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;

    move-object v8, v1

    move-object/from16 v9, v16

    move-object/from16 v12, v17

    move-wide/from16 v10, v18

    invoke-direct/range {v8 .. v13}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;-><init>(Lkotlin/jvm/functions/Function1;JLxb2;LV31;)V

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->getLambda-4$adapty_ui_release()LHe0;

    move-result-object v7

    const/high16 v9, 0x30000000

    const/16 v10, 0x1fe

    move-object/from16 v8, p1

    invoke-static/range {v1 .. v10}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    const/4 v0, 0x1

    .line 75
    invoke-virtual {v14, v0}, LfC;->p(Z)V

    .line 76
    invoke-virtual {v14, v0}, LfC;->p(Z)V

    .line 77
    invoke-virtual {v14, v0}, LfC;->p(Z)V

    return-void
.end method
