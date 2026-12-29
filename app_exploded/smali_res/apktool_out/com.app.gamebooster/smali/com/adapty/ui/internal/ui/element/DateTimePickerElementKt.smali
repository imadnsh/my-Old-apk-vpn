.class public final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001b\u001a3\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a]\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0015\u001a]\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u0015\u001a3\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001dH\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a?\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003\u00a2\u0006\u0004\u0008\"\u0010#\u001a1\u0010&\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040$H\u0003\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u0013\u0010(\u001a\u00020\u0006*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008(\u0010)\u001a!\u0010-\u001a\u00020**\u00020*2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008+\u0010,\u001a#\u0010/\u001a\u00020.2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008/\u00100\u001a\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00082\u00103\u001a\u0017\u00104\u001a\u00020%2\u0006\u00101\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00084\u00105\u001a\u001f\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00087\u00108\u001a\'\u0010;\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008;\u0010<\u001a7\u0010@\u001a\u00020\n2\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020%2\u0006\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008@\u0010A\u001a\u001f\u0010B\u001a\u00020%2\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008B\u0010C\u001a+\u0010D\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008D\u0010E\u001a\u0017\u0010F\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008F\u0010G\u001a\u0017\u0010H\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008H\u0010G\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006I"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;",
        "element",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "DateTimePickerContent",
        "(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V",
        "",
        "currentMs",
        "",
        "showDate",
        "showTime",
        "minMs",
        "maxMs",
        "Lzz;",
        "tint",
        "onChange",
        "GraphicalPicker-V-9fs2A",
        "(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V",
        "GraphicalPicker",
        "WheelPicker-V-9fs2A",
        "WheelPicker",
        "CompactPicker-V-9fs2A",
        "CompactPicker",
        "",
        "label",
        "Lkotlin/Function0;",
        "onClick",
        "CompactChip-iJQMabo",
        "(Ljava/lang/String;JLte0;LXB;I)V",
        "CompactChip",
        "InlineDatePicker",
        "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V",
        "Lkotlin/Function2;",
        "",
        "InlineTimePicker",
        "(JLkotlin/jvm/functions/Function2;LXB;I)V",
        "consumePointerInput",
        "(Lh11;)Lh11;",
        "LKz;",
        "withTint-4WTKRHQ",
        "(LKz;J)LKz;",
        "withTint",
        "LjP1;",
        "rangeSelectableDates",
        "(Ljava/lang/Long;Ljava/lang/Long;)LjP1;",
        "ms",
        "startOfDayUtc",
        "(J)J",
        "yearOf",
        "(J)I",
        "dateMs",
        "combineDateAndTime",
        "(JJ)J",
        "hour",
        "minute",
        "replaceTime",
        "(JII)J",
        "year",
        "month",
        "day",
        "buildMs",
        "(IIIII)J",
        "daysInMonth",
        "(II)I",
        "clampMs",
        "(JLjava/lang/Long;Ljava/lang/Long;)J",
        "formatDate",
        "(J)Ljava/lang/String;",
        "formatTime",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final CompactChip-iJQMabo(Ljava/lang/String;JLte0;LXB;I)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Lte0;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-wide/from16 v2, p1

    move-object/from16 v0, p3

    move/from16 v1, p5

    move-object/from16 v4, p4

    check-cast v4, LfC;

    const v5, -0x7421ddf5

    invoke-virtual {v4, v5}, LfC;->a0(I)LfC;

    and-int/lit8 v5, v1, 0xe

    if-nez v5, :cond_1

    move-object/from16 v5, p0

    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v1

    goto :goto_1

    :cond_1
    move-object/from16 v5, p0

    move v6, v1

    :goto_1
    and-int/lit8 v7, v1, 0x70

    if-nez v7, :cond_3

    invoke-virtual {v4, v2, v3}, LfC;->e(J)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v6, v7

    :cond_3
    and-int/lit16 v7, v1, 0x380

    if-nez v7, :cond_5

    invoke-virtual {v4, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x100

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v6, v7

    :cond_5
    and-int/lit16 v7, v6, 0x2db

    const/16 v8, 0x92

    if-ne v7, v8, :cond_7

    invoke-virtual {v4}, LfC;->A()Z

    move-result v7

    if-nez v7, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v4}, LfC;->R()V

    move-object v0, v4

    goto/16 :goto_6

    :cond_7
    :goto_4
    const v7, 0x3df5c28f    # 0.12f

    invoke-static {v7, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v7

    const/16 v9, 0x8

    int-to-float v9, v9

    invoke-static {v9}, LTJ1;->a(F)LSJ1;

    move-result-object v10

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v7, v8, v10}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v7

    invoke-virtual {v4, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v8, :cond_8

    sget-object v8, LWB;->a:LZ81;

    if-ne v10, v8, :cond_9

    :cond_8
    new-instance v10, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactChip$1$1;

    invoke-direct {v10, v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactChip$1$1;-><init>(Lte0;)V

    invoke-virtual {v4, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v10, Lte0;

    const/4 v8, 0x7

    invoke-static {v7, v10, v8}, Ls81;->q(Lh11;Lte0;I)Lh11;

    move-result-object v7

    const/16 v8, 0xc

    int-to-float v8, v8

    invoke-static {v7, v8, v9}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v7

    sget-object v8, LyV0;->b:LDn;

    const/4 v9, 0x0

    invoke-static {v9, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v9, v4, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v4, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v12, v4, LfC;->S:Z

    if-eqz v12, :cond_a

    invoke-virtual {v4, v11}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_a
    invoke-virtual {v4}, LfC;->m0()V

    :goto_5
    sget-object v11, LTB;->f:LAb;

    invoke-static {v4, v8, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v4, v10, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->g:LAb;

    iget-boolean v10, v4, LfC;->S:Z

    if-nez v10, :cond_b

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_c

    :cond_b
    invoke-static {v9, v4, v9, v8}, LLz;->s(ILfC;ILAb;)V

    :cond_c
    sget-object v8, LTB;->d:LAb;

    invoke-static {v4, v7, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    and-int/lit8 v7, v6, 0xe

    shl-int/lit8 v6, v6, 0x3

    and-int/lit16 v6, v6, 0x380

    or-int v19, v7, v6

    const/16 v20, 0x0

    const v21, 0x1fffa

    const/4 v1, 0x0

    move-object/from16 v18, v4

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v21}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v0, v18

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    :goto_6
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-nez v6, :cond_d

    return-void

    :cond_d
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactChip$3;

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactChip$3;-><init>(Ljava/lang/String;JLte0;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final CompactPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZ",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function1;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-wide/from16 v4, p0

    move/from16 v6, p2

    move/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-wide/from16 v11, p6

    move/from16 v0, p10

    move-object/from16 v14, p9

    check-cast v14, LfC;

    const v1, 0x3e0ed769

    invoke-virtual {v14, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v0, 0xe

    if-nez v1, :cond_1

    invoke-virtual {v14, v4, v5}, LfC;->e(J)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v0

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    and-int/lit8 v2, v0, 0x70

    if-nez v2, :cond_3

    invoke-virtual {v14, v6}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v0, 0x380

    if-nez v2, :cond_5

    invoke-virtual {v14, v7}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v0, 0x1c00

    if-nez v2, :cond_7

    invoke-virtual {v14, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    const v2, 0xe000

    and-int/2addr v2, v0

    if-nez v2, :cond_9

    invoke-virtual {v14, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v1, v2

    :cond_9
    const/high16 v2, 0x70000

    and-int/2addr v2, v0

    if-nez v2, :cond_b

    invoke-virtual {v14, v11, v12}, LfC;->e(J)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v2, 0x10000

    :goto_6
    or-int/2addr v1, v2

    :cond_b
    const/high16 v2, 0x380000

    and-int/2addr v2, v0

    move-object/from16 v3, p8

    if-nez v2, :cond_d

    invoke-virtual {v14, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    const/high16 v2, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v2, 0x80000

    :goto_7
    or-int/2addr v1, v2

    :cond_d
    const v2, 0x2db6db

    and-int/2addr v2, v1

    const v10, 0x92492

    if-ne v2, v10, :cond_f

    invoke-virtual {v14}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual {v14}, LfC;->R()V

    goto/16 :goto_d

    :cond_f
    :goto_8
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v10, LWB;->a:LZ81;

    if-ne v2, v10, :cond_10

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v2

    invoke-virtual {v14, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v2, LV31;

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v10, :cond_11

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v13}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v13

    invoke-virtual {v14, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v13, LV31;

    const/16 v15, 0x8

    int-to-float v15, v15

    invoke-static {v15}, LLh;->g(F)LJh;

    move-result-object v15

    sget-object v0, LyV0;->l:LCn;

    move/from16 p9, v1

    const/16 v1, 0x36

    invoke-static {v15, v0, v14, v1}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    iget-wide v3, v14, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v3

    sget-object v4, Le11;->a:Le11;

    invoke-static {v14, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v14}, LfC;->c0()V

    iget-boolean v15, v14, LfC;->S:Z

    if-eqz v15, :cond_12

    invoke-virtual {v14, v5}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v14}, LfC;->m0()V

    :goto_9
    sget-object v5, LTB;->f:LAb;

    invoke-static {v14, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v14, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v3, v14, LfC;->S:Z

    if-nez v3, :cond_13

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    :cond_13
    invoke-static {v1, v14, v1, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_14
    sget-object v0, LTB;->d:LAb;

    invoke-static {v14, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, -0x1c05c07

    invoke-virtual {v14, v0}, LfC;->Z(I)V

    if-eqz v6, :cond_17

    invoke-static/range {p0 .. p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->formatDate(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_15

    if-ne v3, v10, :cond_16

    :cond_15
    new-instance v3, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$1$1$1;

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$1$1$1;-><init>(LV31;)V

    invoke-virtual {v14, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v3, Lte0;

    shr-int/lit8 v1, p9, 0xc

    and-int/lit8 v15, v1, 0x70

    move-object v1, v10

    move-object v10, v0

    move-object v0, v13

    move-object v13, v3

    invoke-static/range {v10 .. v15}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactChip-iJQMabo(Ljava/lang/String;JLte0;LXB;I)V

    goto :goto_a

    :cond_17
    move-object v1, v10

    move-object v0, v13

    :goto_a
    const/4 v3, 0x0

    invoke-virtual {v14, v3}, LfC;->p(Z)V

    const v4, -0x1c05b3d

    invoke-virtual {v14, v4}, LfC;->Z(I)V

    if-eqz v7, :cond_1a

    invoke-static/range {p0 .. p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->formatTime(J)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v14, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_18

    if-ne v5, v1, :cond_19

    :cond_18
    new-instance v5, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$1$2$1;

    invoke-direct {v5, v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$1$2$1;-><init>(LV31;)V

    invoke-virtual {v14, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_19
    move-object v13, v5

    check-cast v13, Lte0;

    shr-int/lit8 v4, p9, 0xc

    and-int/lit8 v15, v4, 0x70

    move-wide/from16 v11, p6

    invoke-static/range {v10 .. v15}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactChip-iJQMabo(Ljava/lang/String;JLte0;LXB;I)V

    goto :goto_b

    :cond_1a
    move-wide/from16 v11, p6

    :goto_b
    invoke-virtual {v14, v3}, LfC;->p(Z)V

    const/4 v4, 0x1

    invoke-virtual {v14, v4}, LfC;->p(Z)V

    const v4, -0x1c05a70

    invoke-virtual {v14, v4}, LfC;->Z(I)V

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker_V_9fs2A$lambda$26(LV31;)Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-static/range {p0 .. p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v14, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v14, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v5, v10

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v5, :cond_1b

    if-ne v10, v1, :cond_1c

    :cond_1b
    invoke-static/range {p4 .. p5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;

    move-result-object v10

    invoke-virtual {v14, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1c
    check-cast v10, LjP1;

    const/16 v5, 0xe

    and-int/lit8 v13, p9, 0xe

    invoke-static {v4, v10, v14, v13, v5}, LNL;->o(Ljava/lang/Long;LjP1;LfC;II)LQL;

    move-result-object v4

    sget-object v5, LMz;->a:LD02;

    invoke-virtual {v14, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKz;

    invoke-static {v5, v11, v12}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->withTint-4WTKRHQ(LKz;J)LKz;

    move-result-object v10

    move-object v13, v0

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;

    move-object/from16 v16, v1

    move-object v1, v2

    move v15, v3

    move-object v2, v4

    move-wide/from16 v4, p0

    move-object/from16 v3, p8

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;-><init>(LV31;LPL;Lkotlin/jvm/functions/Function1;J)V

    const v1, -0x5b294fe8

    invoke-static {v14, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-wide/from16 v6, p0

    move-object v0, v10

    move-object v4, v14

    invoke-static/range {v0 .. v5}, LUW0;->a(LKz;LfT1;Lrh2;LwB;LXB;I)V

    goto :goto_c

    :cond_1d
    move-wide/from16 v6, p0

    move-object v13, v0

    move-object/from16 v16, v1

    move v15, v3

    :goto_c
    invoke-virtual {v14, v15}, LfC;->p(Z)V

    invoke-static {v13}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker_V_9fs2A$lambda$29(LV31;)Z

    move-result v0

    if-eqz v0, :cond_20

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v14, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1e

    move-object/from16 v0, v16

    if-ne v1, v0, :cond_1f

    :cond_1e
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    invoke-virtual {v1, v6, v7}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-virtual {v14, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1f
    check-cast v1, Ljava/util/Calendar;

    const/16 v0, 0xb

    invoke-virtual {v1, v0}, Ljava/util/Calendar;->get(I)I

    move-result v0

    const/16 v2, 0xc

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v14}, Lvb2;->t(IILfC;)Lzb2;

    move-result-object v2

    sget-object v0, LMz;->a:LD02;

    invoke-virtual {v14, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    invoke-static {v0, v11, v12}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->withTint-4WTKRHQ(LKz;J)LKz;

    move-result-object v10

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;

    move-object/from16 v3, p8

    move-wide v4, v6

    move-object v1, v13

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;-><init>(LV31;Lxb2;Lkotlin/jvm/functions/Function1;J)V

    const v1, -0x49bb18f1

    invoke-static {v14, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, v10

    move-object v4, v14

    invoke-static/range {v0 .. v5}, LUW0;->a(LKz;LfT1;Lrh2;LwB;LXB;I)V

    :cond_20
    :goto_d
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v13

    if-nez v13, :cond_21

    return-void

    :cond_21
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$4;

    move-wide/from16 v1, p0

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v10, p10

    move-object v5, v8

    move-object v6, v9

    move-wide v7, v11

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$4;-><init>(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;I)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final CompactPicker_V_9fs2A$lambda$26(LV31;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final CompactPicker_V_9fs2A$lambda$27(LV31;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Z)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final CompactPicker_V_9fs2A$lambda$29(LV31;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final CompactPicker_V_9fs2A$lambda$30(LV31;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Z)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final DateTimePickerContent(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v4, p0

    move-object/from16 v3, p1

    move-object/from16 v6, p2

    move/from16 v7, p4

    move-object/from16 v8, p3

    check-cast v8, LfC;

    const v0, -0x43093323

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v7, 0xe

    const/4 v9, 0x2

    if-nez v0, :cond_1

    invoke-virtual {v8, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v9

    :goto_0
    or-int/2addr v0, v7

    goto :goto_1

    :cond_1
    move v0, v7

    :goto_1
    and-int/lit8 v1, v7, 0x70

    if-nez v1, :cond_3

    invoke-virtual {v8, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v7, 0x380

    if-nez v1, :cond_5

    invoke-virtual {v8, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v0, v0, 0x2db

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual {v8}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v8}, LfC;->R()V

    move-object v2, v8

    goto/16 :goto_21

    :cond_7
    :goto_4
    const/4 v10, 0x0

    invoke-static {v8, v10}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v0

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v1

    invoke-virtual {v8, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_8

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v8, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v1

    const/16 v13, 0x40

    invoke-static {v0, v1, v8, v13}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsLong(Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    move-wide v13, v0

    goto :goto_5

    :cond_9
    move-wide v13, v11

    :goto_5
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    const v1, 0x2c73ca87

    invoke-virtual {v8, v1}, LfC;->Z(I)V

    const/4 v15, 0x1

    if-nez v0, :cond_a

    move v15, v10

    const/4 v10, 0x0

    goto/16 :goto_11

    :cond_a
    const v1, 0x35dd10f2

    invoke-static {v8, v1, v0, v8, v10}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_b

    move v15, v10

    :goto_6
    const/4 v10, 0x0

    goto/16 :goto_10

    :cond_b
    invoke-virtual {v0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v16

    check-cast v17, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v10

    invoke-interface {v10, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_c

    goto :goto_8

    :cond_c
    const/4 v10, 0x0

    goto :goto_7

    :cond_d
    const/16 v16, 0x0

    :goto_8
    check-cast v16, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v16, :cond_e

    const/4 v0, -0x1

    goto :goto_9

    :cond_e
    sget-object v0, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v0, v0, v10

    :goto_9
    if-eq v0, v15, :cond_16

    if-eq v0, v9, :cond_f

    const v0, -0x60dd23f5

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, LfC;->p(Z)V

    move v15, v0

    goto :goto_6

    :cond_f
    const/4 v0, 0x0

    const v10, 0x2e6c7a8f

    const v9, -0x4792b755

    invoke-static {v8, v10, v8, v0, v9}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v9

    const/16 v10, 0x188

    invoke-static {v9, v1, v15, v8, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v0

    if-eqz v0, :cond_11

    instance-of v15, v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v15, :cond_10

    const/4 v0, 0x0

    :cond_10
    check-cast v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    :goto_a
    const/4 v15, 0x0

    goto :goto_b

    :cond_11
    const/4 v0, 0x0

    goto :goto_a

    :goto_b
    invoke-static {v9, v1, v15, v8, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    if-eqz v1, :cond_13

    instance-of v9, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v9, :cond_12

    const/4 v1, 0x0

    :cond_12
    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_c

    :cond_13
    const/4 v1, 0x0

    :goto_c
    if-eqz v0, :cond_14

    if-eqz v1, :cond_14

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v9, v0, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    move-object v0, v9

    :goto_d
    const/4 v15, 0x0

    goto :goto_e

    :cond_14
    if-eqz v1, :cond_15

    new-instance v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v9, 0x2

    const/4 v10, 0x0

    invoke-direct {v0, v1, v10, v9, v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_d

    :cond_15
    const/4 v0, 0x0

    goto :goto_d

    :goto_e
    invoke-virtual {v8, v15}, LfC;->p(Z)V

    invoke-virtual {v8, v15}, LfC;->p(Z)V

    move-object v10, v0

    goto :goto_10

    :cond_16
    const v0, 0x2e6c79e3

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    invoke-virtual {v8, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v0, :cond_17

    if-ne v9, v2, :cond_19

    :cond_17
    new-instance v10, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v1}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v1

    const/4 v9, 0x2

    const/4 v15, 0x0

    invoke-direct {v0, v1, v15, v9, v15}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v10, v0, v15, v9, v15}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v0

    instance-of v0, v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v0, :cond_18

    goto :goto_f

    :cond_18
    const/4 v10, 0x0

    :goto_f
    invoke-virtual {v8, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v9, v10

    :cond_19
    move-object v10, v9

    check-cast v10, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v15, 0x0

    invoke-virtual {v8, v15}, LfC;->p(Z)V

    :goto_10
    invoke-virtual {v8, v15}, LfC;->p(Z)V

    :goto_11
    invoke-virtual {v8, v15}, LfC;->p(Z)V

    if-eqz v10, :cond_1a

    invoke-virtual {v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v0, :cond_1a

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result v0

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v0

    new-instance v10, Lzz;

    invoke-direct {v10, v0, v1}, Lzz;-><init>(J)V

    goto :goto_12

    :cond_1a
    const/4 v10, 0x0

    :goto_12
    const v0, 0x2c73ca78

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    if-nez v10, :cond_1b

    sget-object v0, LMz;->a:LD02;

    invoke-virtual {v8, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-wide v0, v0, LKz;->a:J

    :goto_13
    move-wide v9, v0

    const/4 v15, 0x0

    goto :goto_14

    :cond_1b
    iget-wide v0, v10, Lzz;->a:J

    goto :goto_13

    :goto_14
    invoke-virtual {v8, v15}, LfC;->p(Z)V

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getMinDate$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object v0

    if-eqz v0, :cond_1c

    invoke-virtual {v0, v11, v12}, Lcom/adapty/ui/internal/ui/attributes/DateTime;->resolveTimestampMs(J)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_15

    :cond_1c
    const/4 v0, 0x0

    :goto_15
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getMaxDate$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object v1

    if-eqz v1, :cond_1d

    invoke-virtual {v1, v11, v12}, Lcom/adapty/ui/internal/ui/attributes/DateTime;->resolveTimestampMs(J)J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    goto :goto_16

    :cond_1d
    const/4 v1, 0x0

    :goto_16
    const v11, 0x2c73cba1

    invoke-virtual {v8, v11}, LfC;->Z(I)V

    if-eqz v0, :cond_20

    if-eqz v1, :cond_20

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v19

    cmp-long v11, v11, v19

    if-lez v11, :cond_20

    invoke-virtual {v8, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v8, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_1e

    if-ne v12, v2, :cond_1f

    :cond_1e
    new-instance v12, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$1$1;

    const/4 v15, 0x0

    invoke-direct {v12, v0, v1, v15}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$1$1;-><init>(Ljava/lang/Long;Ljava/lang/Long;LyF;)V

    invoke-virtual {v8, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1f
    check-cast v12, Lkotlin/jvm/functions/Function2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-static {v8, v0, v12}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object v12, v1

    :goto_17
    const/4 v15, 0x0

    goto :goto_18

    :cond_20
    move-object v12, v0

    goto :goto_17

    :goto_18
    invoke-virtual {v8, v15}, LfC;->p(Z)V

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getComponents$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getDate()Z

    move-result v0

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getComponents$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    move-result-object v11

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getHourAndMinute()Z

    move-result v11

    if-nez v0, :cond_21

    if-nez v11, :cond_21

    sget-object v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->Companion:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;->getDefault()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    move-result-object v0

    :goto_19
    move-object v11, v0

    goto :goto_1a

    :cond_21
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getComponents$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    move-result-object v0

    goto :goto_19

    :goto_1a
    filled-new-array {v12, v1, v3, v4, v5}, [Ljava/lang/Object;

    move-result-object v0

    move-object/from16 p3, v0

    const/4 v15, 0x0

    const/16 v19, 0x0

    :goto_1b
    const/4 v0, 0x5

    if-ge v15, v0, :cond_22

    aget-object v0, p3, v15

    invoke-virtual {v8, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    or-int v19, v19, v0

    add-int/lit8 v15, v15, 0x1

    goto :goto_1b

    :cond_22
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v19, :cond_24

    if-ne v0, v2, :cond_23

    goto :goto_1c

    :cond_23
    move-object v2, v1

    goto :goto_1d

    :cond_24
    :goto_1c
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;

    move-object v2, v1

    move-object v1, v12

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;-><init>(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-virtual {v8, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_1d
    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v1

    invoke-virtual {v8, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_25

    move-object v1, v6

    goto :goto_1e

    :cond_25
    invoke-static {v6}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->consumePointerInput(Lh11;)Lh11;

    move-result-object v1

    :goto_1e
    sget-object v5, LyV0;->b:LDn;

    const/4 v15, 0x0

    invoke-static {v15, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    move-wide/from16 v19, v9

    iget-wide v9, v8, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v8, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    move-object/from16 p3, v0

    iget-boolean v0, v8, LfC;->S:Z

    if-eqz v0, :cond_26

    invoke-virtual {v8, v15}, LfC;->k(Lte0;)V

    goto :goto_1f

    :cond_26
    invoke-virtual {v8}, LfC;->m0()V

    :goto_1f
    sget-object v0, LTB;->f:LAb;

    invoke-static {v8, v5, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v8, v10, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v5, v8, LfC;->S:Z

    if-nez v5, :cond_27

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v5, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_28

    :cond_27
    invoke-static {v9, v8, v9, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_28
    sget-object v0, LTB;->d:LAb;

    invoke-static {v8, v1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getKind$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2b

    const/4 v9, 0x2

    if-eq v0, v9, :cond_2a

    const/4 v5, 0x3

    if-eq v0, v5, :cond_29

    const v0, 0x6cf8c53d

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    const/4 v15, 0x0

    invoke-virtual {v8, v15}, LfC;->p(Z)V

    move-object v2, v8

    goto/16 :goto_20

    :cond_29
    const/4 v15, 0x0

    const v0, 0x6cf8c402

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getDate()Z

    move-result v10

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getHourAndMinute()Z

    move-result v11

    const/16 v18, 0x0

    move-object/from16 v16, p3

    move-object/from16 v17, v8

    move-wide v8, v13

    move v0, v15

    move-wide/from16 v14, v19

    move-object v13, v2

    invoke-static/range {v8 .. v18}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    move-object/from16 v2, v17

    invoke-virtual {v2, v0}, LfC;->p(Z)V

    goto :goto_20

    :cond_2a
    move-wide v15, v13

    move-object v13, v2

    move-object v2, v8

    move-wide v8, v15

    move-object/from16 v16, p3

    move-wide/from16 v14, v19

    const/4 v0, 0x0

    const v5, 0x6cf8c2a0

    invoke-virtual {v2, v5}, LfC;->Z(I)V

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getDate()Z

    move-result v10

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getHourAndMinute()Z

    move-result v11

    const/16 v18, 0x0

    move-object/from16 v17, v2

    invoke-static/range {v8 .. v18}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->WheelPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    invoke-virtual {v2, v0}, LfC;->p(Z)V

    goto :goto_20

    :cond_2b
    move-wide v15, v13

    move-object v13, v2

    move-object v2, v8

    move-wide v8, v15

    move-object/from16 v16, p3

    move-wide/from16 v14, v19

    const/4 v0, 0x0

    const v5, 0x6cf8c140

    invoke-virtual {v2, v5}, LfC;->Z(I)V

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getDate()Z

    move-result v10

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->getHourAndMinute()Z

    move-result v11

    const/16 v18, 0x0

    move-object/from16 v17, v2

    invoke-static/range {v8 .. v18}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    invoke-virtual {v2, v0}, LfC;->p(Z)V

    :goto_20
    invoke-virtual {v2, v1}, LfC;->p(Z)V

    :goto_21
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v0

    if-nez v0, :cond_2c

    return-void

    :cond_2c
    new-instance v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$3;

    invoke-direct {v1, v4, v3, v6, v7}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$3;-><init>(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    iput-object v1, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZ",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function1;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-wide/from16 v7, p6

    move/from16 v10, p10

    move-object/from16 v4, p9

    check-cast v4, LfC;

    const v0, -0x78963f27

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v10, 0xe

    move-wide/from16 v13, p0

    if-nez v0, :cond_1

    invoke-virtual {v4, v13, v14}, LfC;->e(J)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v1, v10, 0x70

    move/from16 v12, p2

    if-nez v1, :cond_3

    invoke-virtual {v4, v12}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v10, 0x380

    if-nez v1, :cond_5

    move/from16 v1, p3

    invoke-virtual {v4, v1}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    goto :goto_4

    :cond_5
    move/from16 v1, p3

    :goto_4
    and-int/lit16 v2, v10, 0x1c00

    move-object/from16 v5, p4

    if-nez v2, :cond_7

    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_5

    :cond_6
    const/16 v2, 0x400

    :goto_5
    or-int/2addr v0, v2

    :cond_7
    const v2, 0xe000

    and-int/2addr v2, v10

    move-object/from16 v6, p5

    if-nez v2, :cond_9

    invoke-virtual {v4, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_6

    :cond_8
    const/16 v2, 0x2000

    :goto_6
    or-int/2addr v0, v2

    :cond_9
    const/high16 v2, 0x70000

    and-int/2addr v2, v10

    if-nez v2, :cond_b

    invoke-virtual {v4, v7, v8}, LfC;->e(J)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v2, 0x10000

    :goto_7
    or-int/2addr v0, v2

    :cond_b
    const/high16 v2, 0x380000

    and-int/2addr v2, v10

    move-object/from16 v9, p8

    if-nez v2, :cond_d

    invoke-virtual {v4, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    const/high16 v2, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v2, 0x80000

    :goto_8
    or-int/2addr v0, v2

    :cond_d
    move/from16 v18, v0

    const v0, 0x2db6db

    and-int v0, v18, v0

    const v2, 0x92492

    if-ne v0, v2, :cond_f

    invoke-virtual {v4}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_e

    goto :goto_9

    :cond_e
    invoke-virtual {v4}, LfC;->R()V

    goto :goto_a

    :cond_f
    :goto_9
    sget-object v0, LMz;->a:LD02;

    invoke-virtual {v4, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    invoke-static {v0, v7, v8}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->withTint-4WTKRHQ(LKz;J)LKz;

    move-result-object v0

    new-instance v11, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;

    move/from16 v19, v1

    move-object v15, v5

    move-object/from16 v16, v6

    move-object/from16 v17, v9

    invoke-direct/range {v11 .. v19}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$1;-><init>(ZJLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;IZ)V

    const v1, 0x24b0c8ad

    invoke-static {v4, v1, v11}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, LUW0;->a(LKz;LfT1;Lrh2;LwB;LXB;I)V

    :goto_a
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_10

    return-void

    :cond_10
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;

    move-wide/from16 v1, p0

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;-><init>(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;I)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final InlineDatePicker(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v9, p4

    move/from16 v0, p6

    move-object/from16 v1, p5

    check-cast v1, LfC;

    const v2, 0x48938eb8    # 302197.75f

    invoke-virtual {v1, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v0, 0xe

    move-wide/from16 v7, p0

    if-nez v2, :cond_1

    invoke-virtual {v1, v7, v8}, LfC;->e(J)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v0

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    and-int/lit8 v5, v0, 0x70

    if-nez v5, :cond_3

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v2, v5

    :cond_3
    and-int/lit16 v5, v0, 0x380

    if-nez v5, :cond_5

    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v2, v5

    :cond_5
    and-int/lit16 v5, v0, 0x1c00

    if-nez v5, :cond_7

    invoke-virtual {v1, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_4

    :cond_6
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v2, v5

    :cond_7
    and-int/lit16 v5, v2, 0x16db

    const/16 v6, 0x492

    if-ne v5, v6, :cond_9

    invoke-virtual {v1}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v1}, LfC;->R()V

    goto :goto_6

    :cond_9
    :goto_5
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v6, v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v11, LWB;->a:LZ81;

    if-nez v6, :cond_a

    if-ne v10, v11, :cond_b

    :cond_a
    invoke-static/range {p2 .. p3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;

    move-result-object v10

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v10, LjP1;

    and-int/lit8 v2, v2, 0xe

    const/4 v6, 0x6

    invoke-static {v5, v10, v1, v2, v6}, LNL;->o(Ljava/lang/Long;LjP1;LfC;II)LQL;

    move-result-object v10

    const v18, 0x36c00

    const/16 v19, 0x46

    move-object v2, v11

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v1

    invoke-static/range {v10 .. v19}, LNL;->b(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;LXB;II)V

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v1, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v6

    invoke-virtual {v1, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_c

    if-ne v6, v2, :cond_d

    :cond_c
    new-instance v5, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1;

    move-object v6, v10

    const/4 v10, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1;-><init>(LPL;JLkotlin/jvm/functions/Function1;LyF;)V

    move-object v10, v6

    invoke-virtual {v1, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_d
    check-cast v6, Lkotlin/jvm/functions/Function2;

    invoke-static {v1, v10, v6}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :goto_6
    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v7

    if-nez v7, :cond_e

    return-void

    :cond_e
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$2;

    move-wide/from16 v1, p0

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$2;-><init>(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final InlineTimePicker(JLkotlin/jvm/functions/Function2;LXB;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object v4, p3

    check-cast v4, LfC;

    const p3, 0x27953276

    invoke-virtual {v4, p3}, LfC;->a0(I)LfC;

    and-int/lit8 p3, p4, 0xe

    if-nez p3, :cond_1

    invoke-virtual {v4, p0, p1}, LfC;->e(J)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x4

    goto :goto_0

    :cond_0
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    goto :goto_1

    :cond_1
    move p3, p4

    :goto_1
    and-int/lit8 v0, p4, 0x70

    if-nez v0, :cond_3

    invoke-virtual {v4, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x20

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p3, v0

    :cond_3
    and-int/lit8 p3, p3, 0x5b

    const/16 v0, 0x12

    if-ne p3, v0, :cond_5

    invoke-virtual {v4}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v4}, LfC;->R()V

    move-object v9, p2

    goto :goto_4

    :cond_5
    :goto_3
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-virtual {v4, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_6

    sget-object p3, LWB;->a:LZ81;

    if-ne v0, p3, :cond_7

    :cond_6
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-virtual {v4, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v0, Ljava/util/Calendar;

    const/16 p3, 0xb

    invoke-virtual {v0, p3}, Ljava/util/Calendar;->get(I)I

    move-result v7

    const/16 p3, 0xc

    invoke-virtual {v0, p3}, Ljava/util/Calendar;->get(I)I

    move-result v8

    invoke-static {v7, v8, v4}, Lvb2;->t(IILfC;)Lzb2;

    move-result-object v0

    const/4 v3, 0x0

    const/16 v5, 0x8

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, Lvb2;->g(Lxb2;Lh11;LXa2;ILXB;I)V

    new-instance v5, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;

    const/4 v10, 0x0

    move-object v9, p2

    move-object v6, v0

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;-><init>(Lxb2;IILkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {v4, v0, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p2

    if-nez p2, :cond_8

    return-void

    :cond_8
    new-instance p3, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$2;

    invoke-direct {p3, p0, p1, v9, p4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$2;-><init>(JLkotlin/jvm/functions/Function2;I)V

    iput-object p3, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final WheelPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 44
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZ",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function1;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-wide/from16 v1, p0

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-wide/from16 v7, p6

    move/from16 v10, p10

    move-object/from16 v0, p9

    check-cast v0, LfC;

    const v9, -0x71491ddf

    invoke-virtual {v0, v9}, LfC;->a0(I)LfC;

    and-int/lit8 v9, v10, 0xe

    const/4 v12, 0x2

    if-nez v9, :cond_1

    invoke-virtual {v0, v1, v2}, LfC;->e(J)Z

    move-result v9

    if-eqz v9, :cond_0

    const/4 v9, 0x4

    goto :goto_0

    :cond_0
    move v9, v12

    :goto_0
    or-int/2addr v9, v10

    goto :goto_1

    :cond_1
    move v9, v10

    :goto_1
    and-int/lit8 v13, v10, 0x70

    if-nez v13, :cond_3

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v13

    if-eqz v13, :cond_2

    const/16 v13, 0x20

    goto :goto_2

    :cond_2
    const/16 v13, 0x10

    :goto_2
    or-int/2addr v9, v13

    :cond_3
    and-int/lit16 v13, v10, 0x380

    if-nez v13, :cond_5

    invoke-virtual {v0, v4}, LfC;->g(Z)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x100

    goto :goto_3

    :cond_4
    const/16 v13, 0x80

    :goto_3
    or-int/2addr v9, v13

    :cond_5
    and-int/lit16 v13, v10, 0x1c00

    if-nez v13, :cond_7

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_6

    const/16 v13, 0x800

    goto :goto_4

    :cond_6
    const/16 v13, 0x400

    :goto_4
    or-int/2addr v9, v13

    :cond_7
    const v13, 0xe000

    and-int/2addr v13, v10

    if-nez v13, :cond_9

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    const/16 v13, 0x4000

    goto :goto_5

    :cond_8
    const/16 v13, 0x2000

    :goto_5
    or-int/2addr v9, v13

    :cond_9
    const/high16 v13, 0x70000

    and-int/2addr v13, v10

    if-nez v13, :cond_b

    invoke-virtual {v0, v7, v8}, LfC;->e(J)Z

    move-result v13

    if-eqz v13, :cond_a

    const/high16 v13, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v13, 0x10000

    :goto_6
    or-int/2addr v9, v13

    :cond_b
    const/high16 v13, 0x380000

    and-int/2addr v13, v10

    move-object/from16 v15, p8

    if-nez v13, :cond_d

    invoke-virtual {v0, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_c

    const/high16 v13, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v13, 0x80000

    :goto_7
    or-int/2addr v9, v13

    :cond_d
    const v13, 0x2db6db

    and-int/2addr v9, v13

    const v13, 0x92492

    if-ne v9, v13, :cond_f

    invoke-virtual {v0}, LfC;->A()Z

    move-result v9

    if-nez v9, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual {v0}, LfC;->R()V

    goto/16 :goto_23

    :cond_f
    :goto_8
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    invoke-virtual {v0, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    sget-object v14, LWB;->a:LZ81;

    if-nez v9, :cond_10

    if-ne v13, v14, :cond_11

    :cond_10
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v13

    invoke-virtual {v13, v1, v2}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-virtual {v0, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v13, Ljava/util/Calendar;

    const/4 v9, 0x1

    invoke-virtual {v13, v9}, Ljava/util/Calendar;->get(I)I

    move-result v11

    invoke-virtual {v13, v12}, Ljava/util/Calendar;->get(I)I

    move-result v9

    const/4 v12, 0x5

    invoke-virtual {v13, v12}, Ljava/util/Calendar;->get(I)I

    move-result v12

    const/16 v1, 0xb

    invoke-virtual {v13, v1}, Ljava/util/Calendar;->get(I)I

    move-result v20

    const/16 v1, 0xc

    invoke-virtual {v13, v1}, Ljava/util/Calendar;->get(I)I

    move-result v21

    if-eqz v5, :cond_12

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->yearOf(J)I

    move-result v2

    goto :goto_9

    :cond_12
    add-int/lit8 v2, v11, -0x64

    :goto_9
    if-eqz v6, :cond_13

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->yearOf(J)I

    move-result v13

    goto :goto_a

    :cond_13
    add-int/lit8 v13, v11, 0x64

    :goto_a
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_14

    if-ne v3, v14, :cond_15

    :cond_14
    invoke-static {v2, v13}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v2, v13}, Ljava/lang/Math;->max(II)I

    move-result v2

    new-instance v3, LBx0;

    const/4 v13, 0x1

    invoke-direct {v3, v1, v2, v13}, Lzx0;-><init>(III)V

    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, Ljava/util/List;

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    const/16 v13, 0xa

    if-nez v1, :cond_16

    if-ne v2, v14, :cond_18

    :cond_16
    move-object v1, v3

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v1, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_17
    invoke-virtual {v0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    check-cast v2, Ljava/util/List;

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v14, :cond_1c

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-static {v1}, Ljava/text/DateFormatSymbols;->getInstance(Ljava/util/Locale;)Ljava/text/DateFormatSymbols;

    move-result-object v1

    invoke-virtual {v1}, Ljava/text/DateFormatSymbols;->getShortMonths()[Ljava/lang/String;

    move-result-object v1

    const-string v4, "symbols.shortMonths"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v4, v1

    const/16 v13, 0xc

    if-lt v13, v4, :cond_19

    invoke-static {v1}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v35, v2

    goto :goto_e

    :cond_19
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v13}, Ljava/util/ArrayList;-><init>(I)V

    array-length v13, v1

    move-object/from16 v19, v1

    const/4 v1, 0x0

    const/16 v22, 0x0

    :goto_c
    if-ge v1, v13, :cond_1b

    move/from16 v23, v1

    aget-object v1, v19, v23

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v34, 0x1

    add-int/lit8 v1, v22, 0x1

    move-object/from16 v35, v2

    const/16 v2, 0xc

    if-ne v1, v2, :cond_1a

    goto :goto_d

    :cond_1a
    add-int/lit8 v17, v23, 0x1

    move/from16 v22, v1

    move/from16 v1, v17

    move-object/from16 v2, v35

    goto :goto_c

    :cond_1b
    move-object/from16 v35, v2

    :goto_d
    move-object v1, v4

    :goto_e
    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_f

    :cond_1c
    move-object/from16 v35, v2

    :goto_f
    check-cast v1, Ljava/util/List;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_1d

    if-ne v4, v14, :cond_1e

    :cond_1d
    invoke-static {v11, v9}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$daysInMonth(II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v4, :cond_20

    if-ne v13, v14, :cond_1f

    goto :goto_10

    :cond_1f
    move-object/from16 v22, v1

    move/from16 v17, v2

    goto :goto_12

    :cond_20
    :goto_10
    new-instance v4, LBx0;

    const/4 v13, 0x1

    invoke-direct {v4, v13, v2, v13}, Lzx0;-><init>(III)V

    new-instance v13, Ljava/util/ArrayList;

    move-object/from16 v22, v1

    move/from16 v17, v2

    const/16 v1, 0xa

    invoke-static {v4, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Lzx0;->a()LAx0;

    move-result-object v1

    :goto_11
    iget-boolean v2, v1, LAx0;->c:Z

    if-eqz v2, :cond_21

    invoke-virtual {v1}, LAx0;->nextInt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_21
    invoke-virtual {v0, v13}, LfC;->j0(Ljava/lang/Object;)V

    :goto_12
    move-object v1, v13

    check-cast v1, Ljava/util/List;

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v14, :cond_23

    new-instance v2, LBx0;

    const/16 v4, 0x17

    move-object/from16 v36, v1

    const/4 v1, 0x0

    const/4 v13, 0x1

    invoke-direct {v2, v1, v4, v13}, Lzx0;-><init>(III)V

    new-instance v1, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v1, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Lzx0;->a()LAx0;

    move-result-object v2

    :goto_13
    iget-boolean v4, v2, LAx0;->c:Z

    if-eqz v4, :cond_22

    invoke-virtual {v2}, LAx0;->nextInt()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    const/4 v13, 0x2

    invoke-static {v13, v4}, Lx12;->P0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_22
    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v1

    goto :goto_14

    :cond_23
    move-object/from16 v36, v1

    :goto_14
    check-cast v2, Ljava/util/List;

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v14, :cond_25

    new-instance v1, LBx0;

    const/16 v4, 0x3b

    move-object/from16 v37, v2

    const/4 v2, 0x0

    const/4 v13, 0x1

    invoke-direct {v1, v2, v4, v13}, Lzx0;-><init>(III)V

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Lzx0;->a()LAx0;

    move-result-object v1

    :goto_15
    iget-boolean v4, v1, LAx0;->c:Z

    if-eqz v4, :cond_24

    invoke-virtual {v1}, LAx0;->nextInt()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    const/4 v13, 0x2

    invoke-static {v13, v4}, Lx12;->P0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_24
    invoke-virtual {v0, v2}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v2

    goto :goto_16

    :cond_25
    move-object/from16 v37, v2

    :goto_16
    check-cast v1, Ljava/util/List;

    const v2, 0x3df5c28f    # 0.12f

    invoke-static {v2, v7, v8}, Lzz;->b(FJ)J

    move-result-wide v24

    sget-object v2, LMz;->a:LD02;

    invoke-virtual {v0, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LKz;

    iget-wide v4, v4, LKz;->q:J

    invoke-virtual {v0, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKz;

    move-object/from16 v38, v1

    iget-wide v1, v2, LKz;->s:J

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-interface {v3, v13}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v13

    if-gez v13, :cond_26

    const/16 v39, 0x0

    goto :goto_17

    :cond_26
    move/from16 v39, v13

    :goto_17
    add-int/lit8 v13, v12, -0x1

    move-wide/from16 v26, v1

    const/16 v34, 0x1

    add-int/lit8 v1, v17, -0x1

    const/4 v2, 0x0

    invoke-static {v13, v2, v1}, Lfk0;->r(III)I

    move-result v1

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v2}, LLh;->g(F)LJh;

    move-result-object v2

    sget-object v13, LyV0;->l:LCn;

    move/from16 p9, v1

    const/high16 v1, 0x3f800000    # 1.0f

    move-object/from16 v40, v3

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    move-wide/from16 v28, v4

    const/16 v4, 0x36

    invoke-static {v2, v13, v0, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v2

    iget-wide v4, v0, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v0, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v6, v0, LfC;->S:Z

    if-eqz v6, :cond_27

    invoke-virtual {v0, v13}, LfC;->k(Lte0;)V

    goto :goto_18

    :cond_27
    invoke-virtual {v0}, LfC;->m0()V

    :goto_18
    sget-object v6, LTB;->f:LAb;

    invoke-static {v0, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v0, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->g:LAb;

    iget-boolean v5, v0, LfC;->S:Z

    if-nez v5, :cond_28

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_29

    :cond_28
    invoke-static {v4, v0, v4, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_29
    sget-object v2, LTB;->d:LAb;

    invoke-static {v0, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x11fea027    # -1.000986E28f

    invoke-virtual {v0, v1}, LfC;->Z(I)V

    const v1, 0x3f4ccccd    # 0.8f

    const/4 v2, 0x6

    sget-object v4, LmK1;->a:LmK1;

    if-eqz p2, :cond_30

    const v5, 0x3f99999a    # 1.2f

    invoke-virtual {v4, v3, v5}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v5

    move-object v6, v14

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    filled-new-array/range {v14 .. v19}, [Ljava/lang/Object;

    move-result-object v13

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_19
    if-ge v14, v2, :cond_2a

    aget-object v2, v13, v14

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v15, v2

    add-int/lit8 v14, v14, 0x1

    const/4 v2, 0x6

    goto :goto_19

    :cond_2a
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v15, :cond_2c

    if-ne v2, v6, :cond_2b

    goto :goto_1a

    :cond_2b
    move-object v14, v2

    move/from16 v18, v9

    move v2, v11

    move v9, v12

    move/from16 v41, v20

    move/from16 v42, v21

    goto :goto_1b

    :cond_2c
    :goto_1a
    new-instance v14, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$1$1;

    move-object/from16 v16, p8

    move v15, v9

    move/from16 v17, v11

    move/from16 v18, v12

    move/from16 v19, v20

    move/from16 v20, v21

    invoke-direct/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$1$1;-><init>(ILkotlin/jvm/functions/Function1;IIII)V

    move/from16 v2, v17

    move/from16 v9, v18

    move/from16 v41, v19

    move/from16 v42, v20

    move/from16 v18, v15

    invoke-virtual {v0, v14}, LfC;->j0(Ljava/lang/Object;)V

    :goto_1b
    move-object v13, v14

    check-cast v13, Lkotlin/jvm/functions/Function1;

    const/16 v32, 0x0

    const/16 v33, 0x7670

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v11, v22

    const/16 v22, 0x0

    const/16 v23, 0x0

    move/from16 v12, v18

    move-wide/from16 v18, v26

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-wide/from16 v20, v28

    const-wide/16 v28, 0x0

    const/16 v31, 0x8

    move-object/from16 v30, v0

    move-object v14, v5

    invoke-static/range {v11 .. v33}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    move-wide/from16 v26, v18

    move-wide/from16 v28, v20

    invoke-virtual {v4, v3, v1}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v5

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    move-object/from16 v15, p8

    filled-new-array/range {v14 .. v19}, [Ljava/lang/Object;

    move-result-object v11

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_1c
    const/4 v15, 0x6

    if-ge v13, v15, :cond_2d

    aget-object v15, v11, v13

    invoke-virtual {v0, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v14, v15

    add-int/lit8 v13, v13, 0x1

    goto :goto_1c

    :cond_2d
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v14, :cond_2f

    if-ne v11, v6, :cond_2e

    goto :goto_1d

    :cond_2e
    move/from16 v43, v42

    move/from16 v42, v41

    move/from16 v41, v9

    move v9, v12

    goto :goto_1e

    :cond_2f
    :goto_1d
    new-instance v14, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;

    move-object/from16 v16, p8

    move/from16 v17, v2

    move v15, v9

    move/from16 v18, v12

    move/from16 v19, v41

    move/from16 v20, v42

    invoke-direct/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;-><init>(ILkotlin/jvm/functions/Function1;IIII)V

    move/from16 v41, v15

    move/from16 v9, v18

    move/from16 v42, v19

    move/from16 v43, v20

    invoke-virtual {v0, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v14

    :goto_1e
    move-object v13, v11

    check-cast v13, Lkotlin/jvm/functions/Function1;

    const/16 v32, 0x0

    const/16 v33, 0x7670

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-wide/from16 v18, v26

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-wide/from16 v20, v28

    const-wide/16 v28, 0x0

    const/16 v31, 0x8

    move/from16 v12, p9

    move-object/from16 v30, v0

    move-object v14, v5

    move-object/from16 v11, v36

    invoke-static/range {v11 .. v33}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    move-wide/from16 v26, v18

    move-wide/from16 v28, v20

    const v0, 0x3f8ccccd    # 1.1f

    invoke-virtual {v4, v3, v0}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v0

    new-instance v13, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$3;

    move-object/from16 v17, p8

    move/from16 v16, v2

    move/from16 v18, v9

    move-object v14, v13

    move-object/from16 v15, v40

    move/from16 v19, v41

    move/from16 v20, v42

    move/from16 v21, v43

    invoke-direct/range {v14 .. v21}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$3;-><init>(Ljava/util/List;ILkotlin/jvm/functions/Function1;IIII)V

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-wide/from16 v18, v26

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-wide/from16 v20, v28

    const-wide/16 v28, 0x0

    move-object v14, v0

    move-object/from16 v11, v35

    move/from16 v12, v39

    invoke-static/range {v11 .. v33}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    move-wide/from16 v26, v18

    move-wide/from16 v28, v20

    move-object/from16 v0, v30

    :goto_1f
    const/4 v5, 0x0

    goto :goto_20

    :cond_30
    move v2, v11

    move/from16 v41, v12

    move-object v6, v14

    move/from16 v42, v20

    move/from16 v43, v21

    goto :goto_1f

    :goto_20
    invoke-virtual {v0, v5}, LfC;->p(Z)V

    if-eqz p3, :cond_37

    invoke-virtual {v4, v3, v1}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v11

    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    move-object/from16 v15, p8

    filled-new-array/range {v14 .. v19}, [Ljava/lang/Object;

    move-result-object v12

    move v13, v5

    move v14, v13

    :goto_21
    const/4 v15, 0x6

    if-ge v13, v15, :cond_31

    aget-object v15, v12, v13

    invoke-virtual {v0, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v14, v15

    add-int/lit8 v13, v13, 0x1

    goto :goto_21

    :cond_31
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v14, :cond_32

    if-ne v12, v6, :cond_33

    :cond_32
    new-instance v14, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$4$1;

    move-object/from16 v16, p8

    move/from16 v17, v2

    move/from16 v18, v9

    move/from16 v19, v41

    move/from16 v15, v42

    move/from16 v20, v43

    invoke-direct/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$4$1;-><init>(ILkotlin/jvm/functions/Function1;IIII)V

    invoke-virtual {v0, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v12, v14

    :cond_33
    move-object v13, v12

    check-cast v13, Lkotlin/jvm/functions/Function1;

    const/16 v32, 0x0

    const/16 v33, 0x7670

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-wide/from16 v18, v26

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-wide/from16 v20, v28

    const-wide/16 v28, 0x0

    const/16 v31, 0x8

    move-object/from16 v30, v0

    move-object v14, v11

    move-object/from16 v11, v37

    move/from16 v12, v42

    invoke-static/range {v11 .. v33}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    move-wide/from16 v26, v18

    move-wide/from16 v28, v20

    invoke-virtual {v4, v3, v1}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v1

    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v18

    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    move-object/from16 v15, p8

    filled-new-array/range {v14 .. v19}, [Ljava/lang/Object;

    move-result-object v3

    move v4, v5

    const/4 v15, 0x6

    :goto_22
    if-ge v4, v15, :cond_34

    aget-object v11, v3, v4

    invoke-virtual {v0, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v5, v11

    add-int/lit8 v4, v4, 0x1

    goto :goto_22

    :cond_34
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v5, :cond_35

    if-ne v3, v6, :cond_36

    :cond_35
    new-instance v14, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$5$1;

    move-object/from16 v16, p8

    move/from16 v17, v2

    move/from16 v18, v9

    move/from16 v19, v41

    move/from16 v20, v42

    move/from16 v15, v43

    invoke-direct/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$5$1;-><init>(ILkotlin/jvm/functions/Function1;IIII)V

    invoke-virtual {v0, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v14

    :cond_36
    move-object v13, v3

    check-cast v13, Lkotlin/jvm/functions/Function1;

    const/16 v32, 0x0

    const/16 v33, 0x7670

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-wide/from16 v18, v26

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-wide/from16 v20, v28

    const-wide/16 v28, 0x0

    const/16 v31, 0x8

    move-object/from16 v30, v0

    move-object v14, v1

    move-object/from16 v11, v38

    move/from16 v12, v43

    invoke-static/range {v11 .. v33}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    :cond_37
    const/4 v13, 0x1

    invoke-virtual {v0, v13}, LfC;->p(Z)V

    :goto_23
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_38

    return-void

    :cond_38
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$2;

    move-wide/from16 v1, p0

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$2;-><init>(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;I)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final synthetic access$CompactChip-iJQMabo(Ljava/lang/String;JLte0;LXB;I)V
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactChip-iJQMabo(Ljava/lang/String;JLte0;LXB;I)V

    return-void
.end method

.method public static final synthetic access$CompactPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 0

    invoke-static/range {p0 .. p10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method

.method public static final synthetic access$CompactPicker_V_9fs2A$lambda$27(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker_V_9fs2A$lambda$27(LV31;Z)V

    return-void
.end method

.method public static final synthetic access$CompactPicker_V_9fs2A$lambda$30(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker_V_9fs2A$lambda$30(LV31;Z)V

    return-void
.end method

.method public static final synthetic access$DateTimePickerContent(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->DateTimePickerContent(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    return-void
.end method

.method public static final synthetic access$GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 0

    invoke-static/range {p0 .. p10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method

.method public static final synthetic access$InlineDatePicker(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 0

    invoke-static/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->InlineDatePicker(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method

.method public static final synthetic access$InlineTimePicker(JLkotlin/jvm/functions/Function2;LXB;I)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->InlineTimePicker(JLkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

.method public static final synthetic access$WheelPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 0

    invoke-static/range {p0 .. p10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->WheelPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method

.method public static final synthetic access$buildMs(IIIII)J
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->buildMs(IIIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$clampMs(JLjava/lang/Long;Ljava/lang/Long;)J
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->clampMs(JLjava/lang/Long;Ljava/lang/Long;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$combineDateAndTime(JJ)J
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->combineDateAndTime(JJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$daysInMonth(II)I
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->daysInMonth(II)I

    move-result p0

    return p0
.end method

.method public static final synthetic access$rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$replaceTime(JII)J
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->replaceTime(JII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$startOfDayUtc(J)J
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->startOfDayUtc(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$yearOf(J)I
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->yearOf(J)I

    move-result p0

    return p0
.end method

.method private static final buildMs(IIIII)J
    .locals 2

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->daysInMonth(II)I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p2, v1, v0}, Lfk0;->r(III)I

    move-result p2

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Calendar;->clear()V

    invoke-virtual {v0, v1, p0}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x2

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x5

    invoke-virtual {v0, p0, p2}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xb

    invoke-virtual {v0, p0, p3}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xc

    invoke-virtual {v0, p0, p4}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xd

    const/4 p1, 0x0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xe

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method private static final clampMs(JLjava/lang/Long;Ljava/lang/Long;)J
    .locals 2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, p0, v0

    if-gez v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    :cond_0
    if-eqz p3, :cond_1

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long p2, p0, v0

    if-lez p2, :cond_1

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    :cond_1
    return-wide p0
.end method

.method private static final combineDateAndTime(JJ)J
    .locals 1

    const-string v0, "UTC"

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object p0

    invoke-virtual {p0, p2, p3}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->get(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    const/4 p1, 0x2

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->get(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    const/4 p1, 0x5

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->get(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method private static final consumePointerInput(Lh11;)Lh11;
    .locals 2

    sget-object v0, LTi2;->a:LTi2;

    sget-object v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;

    invoke-static {p0, v0, v1}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method private static final daysInMonth(II)I
    .locals 2

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Calendar;->clear()V

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p0}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x2

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x5

    invoke-virtual {v0, p0, v1}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0, p0}, Ljava/util/Calendar;->getActualMaximum(I)I

    move-result p0

    return p0
.end method

.method private static final formatDate(J)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "MMM d, yyyy"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "SimpleDateFormat(\"MMM d,\u2026fault()).format(Date(ms))"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private static final formatTime(J)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "h:mm a"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "SimpleDateFormat(\"h:mm a\u2026fault()).format(Date(ms))"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private static final rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;
    .locals 1

    if-nez p0, :cond_0

    if-nez p1, :cond_0

    sget-object p0, LXK;->d:LUK;

    return-object p0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;-><init>(Ljava/lang/Long;Ljava/lang/Long;)V

    return-object v0
.end method

.method private static final replaceTime(JII)J
    .locals 1

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/16 p0, 0xb

    invoke-virtual {v0, p0, p2}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xc

    invoke-virtual {v0, p0, p3}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xd

    const/4 p1, 0x0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xe

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method private static final startOfDayUtc(J)J
    .locals 1

    const-string v0, "UTC"

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/16 p0, 0xb

    const/4 p1, 0x0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xc

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xd

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xe

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method private static final withTint-4WTKRHQ(LKz;J)LKz;
    .locals 73

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    const v3, 0x3df5c28f    # 0.12f

    invoke-static {v3, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v5

    invoke-static {v3, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v23

    iget-wide v3, v0, LKz;->b:J

    iget-wide v9, v0, LKz;->e:J

    iget-wide v11, v0, LKz;->f:J

    iget-wide v13, v0, LKz;->g:J

    iget-wide v7, v0, LKz;->h:J

    iget-wide v1, v0, LKz;->i:J

    move-wide/from16 v17, v1

    iget-wide v1, v0, LKz;->k:J

    move-wide/from16 v21, v1

    iget-wide v1, v0, LKz;->n:J

    move-wide/from16 v27, v1

    iget-wide v1, v0, LKz;->o:J

    move-wide/from16 v29, v1

    iget-wide v1, v0, LKz;->p:J

    move-wide/from16 v31, v1

    iget-wide v1, v0, LKz;->q:J

    move-wide/from16 v33, v1

    iget-wide v1, v0, LKz;->r:J

    move-wide/from16 v35, v1

    iget-wide v1, v0, LKz;->s:J

    move-wide/from16 v37, v1

    iget-wide v1, v0, LKz;->t:J

    move-wide/from16 v39, v1

    iget-wide v1, v0, LKz;->u:J

    move-wide/from16 v41, v1

    iget-wide v1, v0, LKz;->v:J

    move-wide/from16 v43, v1

    iget-wide v1, v0, LKz;->w:J

    move-wide/from16 v45, v1

    iget-wide v1, v0, LKz;->x:J

    move-wide/from16 v47, v1

    iget-wide v1, v0, LKz;->y:J

    move-wide/from16 v49, v1

    iget-wide v1, v0, LKz;->z:J

    move-wide/from16 v51, v1

    iget-wide v1, v0, LKz;->A:J

    move-wide/from16 v53, v1

    iget-wide v1, v0, LKz;->B:J

    move-wide/from16 v55, v1

    iget-wide v1, v0, LKz;->C:J

    move-wide/from16 v57, v1

    iget-wide v1, v0, LKz;->D:J

    move-wide/from16 v59, v1

    iget-wide v1, v0, LKz;->E:J

    move-wide/from16 v61, v1

    iget-wide v1, v0, LKz;->F:J

    move-wide/from16 v63, v1

    iget-wide v1, v0, LKz;->G:J

    move-wide/from16 v65, v1

    iget-wide v1, v0, LKz;->H:J

    move-wide/from16 v67, v1

    iget-wide v1, v0, LKz;->I:J

    move-wide/from16 v69, v1

    iget-wide v0, v0, LKz;->J:J

    move-wide/from16 v71, v0

    new-instance v0, LKz;

    move-wide v15, v7

    move-wide/from16 v7, p1

    move-wide/from16 v19, p1

    move-wide/from16 v25, p1

    move-wide/from16 v1, p1

    invoke-direct/range {v0 .. v72}, LKz;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    return-object v0
.end method

.method private static final yearOf(J)I
    .locals 1

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Ljava/util/Calendar;->get(I)I

    move-result p0

    return p0
.end method
