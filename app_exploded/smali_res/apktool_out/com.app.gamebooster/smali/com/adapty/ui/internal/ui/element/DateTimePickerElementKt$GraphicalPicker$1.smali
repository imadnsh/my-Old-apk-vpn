.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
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
.field final synthetic $$dirty:I

.field final synthetic $currentMs:J

.field final synthetic $maxMs:Ljava/lang/Long;

.field final synthetic $minMs:Ljava/lang/Long;

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $showDate:Z

.field final synthetic $showTime:Z


# direct methods
.method public constructor <init>(ZJLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZJ",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1;",
            "IZ)V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$showDate:Z

    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$currentMs:J

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$minMs:Ljava/lang/Long;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$maxMs:Ljava/lang/Long;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iput p7, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$$dirty:I

    iput-boolean p8, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$showTime:Z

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object v1, v6

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    const/16 v1, 0xc

    int-to-float v1, v1

    .line 4
    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    iget-boolean v2, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$showDate:Z

    iget-wide v3, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$currentMs:J

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$minMs:Ljava/lang/Long;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$maxMs:Ljava/lang/Long;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget v9, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$$dirty:I

    iget-boolean v10, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;->$showTime:Z

    .line 5
    sget-object v11, LyV0;->n:LBn;

    const/4 v12, 0x6

    .line 6
    invoke-static {v1, v11, v6, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    .line 7
    invoke-static {v6}, Lrh0;->y(LXB;)I

    move-result v11

    .line 8
    move-object v12, v6

    check-cast v12, LfC;

    .line 9
    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v13

    .line 10
    sget-object v14, Le11;->a:Le11;

    invoke-static {v6, v14}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    .line 11
    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v15, LTB;->b:LQC;

    .line 13
    invoke-virtual {v12}, LfC;->c0()V

    .line 14
    iget-boolean v0, v12, LfC;->S:Z

    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {v12, v15}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {v12}, LfC;->m0()V

    .line 17
    :goto_1
    sget-object v0, LTB;->f:LAb;

    .line 18
    invoke-static {v6, v1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 19
    sget-object v0, LTB;->e:LAb;

    .line 20
    invoke-static {v6, v13, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v0, LTB;->g:LAb;

    .line 22
    iget-boolean v1, v12, LfC;->S:Z

    if-nez v1, :cond_3

    .line 23
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v1, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 24
    :cond_3
    invoke-static {v11, v12, v11, v0}, LLz;->s(ILfC;ILAb;)V

    .line 25
    :cond_4
    sget-object v0, LTB;->d:LAb;

    .line 26
    invoke-static {v6, v14, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x67e22344

    .line 27
    invoke-virtual {v12, v0}, LfC;->Z(I)V

    .line 28
    sget-object v0, LWB;->a:LZ81;

    if-eqz v2, :cond_7

    .line 29
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 30
    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v2

    .line 31
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_5

    if-ne v2, v0, :cond_6

    .line 32
    :cond_5
    new-instance v2, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1$1$1$1;

    invoke-direct {v2, v8, v3, v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;J)V

    .line 33
    invoke-virtual {v12, v2}, LfC;->j0(Ljava/lang/Object;)V

    .line 34
    :cond_6
    check-cast v2, Lkotlin/jvm/functions/Function1;

    and-int/lit8 v1, v9, 0xe

    shr-int/lit8 v11, v9, 0x6

    and-int/lit8 v13, v11, 0x70

    or-int/2addr v1, v13

    and-int/lit16 v11, v11, 0x380

    or-int/2addr v1, v11

    move-object/from16 v16, v7

    move v7, v1

    move-object/from16 v17, v5

    move-object v5, v2

    move-wide v1, v3

    move-object/from16 v3, v17

    move-object/from16 v4, v16

    .line 35
    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$InlineDatePicker(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_2

    :cond_7
    move-wide v1, v3

    :goto_2
    const/4 v3, 0x0

    .line 36
    invoke-virtual {v12, v3}, LfC;->p(Z)V

    if-eqz v10, :cond_a

    .line 37
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    .line 38
    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v12, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v4

    .line 39
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_8

    if-ne v4, v0, :cond_9

    .line 40
    :cond_8
    new-instance v4, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1$1$2$1;

    invoke-direct {v4, v8, v1, v2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1$1$2$1;-><init>(Lkotlin/jvm/functions/Function1;J)V

    .line 41
    invoke-virtual {v12, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 42
    :cond_9
    check-cast v4, Lkotlin/jvm/functions/Function2;

    and-int/lit8 v0, v9, 0xe

    .line 43
    invoke-static {v1, v2, v4, v6, v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$InlineTimePicker(JLkotlin/jvm/functions/Function2;LXB;I)V

    :cond_a
    const/4 v0, 0x1

    .line 44
    invoke-virtual {v12, v0}, LfC;->p(Z)V

    return-void
.end method
