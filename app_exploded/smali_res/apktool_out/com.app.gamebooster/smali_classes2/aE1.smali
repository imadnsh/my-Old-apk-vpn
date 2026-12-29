.class public final LaE1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/inputmethod/InputConnection;


# instance fields
.field public final a:LOw2;

.field public final b:Z

.field public final c:LeN0;

.field public final d:Lq82;

.field public final e:LBn2;

.field public f:I

.field public g:LB82;

.field public h:I

.field public i:Z

.field public final j:Ljava/util/ArrayList;

.field public k:Z


# direct methods
.method public constructor <init>(LB82;LOw2;ZLeN0;Lq82;LBn2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LaE1;->a:LOw2;

    iput-boolean p3, p0, LaE1;->b:Z

    iput-object p4, p0, LaE1;->c:LeN0;

    iput-object p5, p0, LaE1;->d:Lq82;

    iput-object p6, p0, LaE1;->e:LBn2;

    iput-object p1, p0, LaE1;->g:LB82;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LaE1;->j:Ljava/util/ArrayList;

    const/4 p1, 0x1

    iput-boolean p1, p0, LaE1;->k:Z

    return-void
.end method


# virtual methods
.method public final a(LfZ;)V
    .locals 1

    iget v0, p0, LaE1;->f:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LaE1;->f:I

    :try_start_0
    iget-object v0, p0, LaE1;->j:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, LaE1;->b()Z

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, LaE1;->b()Z

    throw p1
.end method

.method public final b()Z
    .locals 3

    iget v0, p0, LaE1;->f:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LaE1;->f:I

    if-nez v0, :cond_0

    iget-object v0, p0, LaE1;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    iget-object v2, p0, LaE1;->a:LOw2;

    iget-object v2, v2, LOw2;->a:Ljava/lang/Object;

    check-cast v2, LfN0;

    iget-object v2, v2, LfN0;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_0
    iget v0, p0, LaE1;->f:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final beginBatchEdit()Z
    .locals 2

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    iget v0, p0, LaE1;->f:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, LaE1;->f:I

    return v1

    :cond_0
    return v0
.end method

.method public final c(I)V
    .locals 2

    new-instance v0, Landroid/view/KeyEvent;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    invoke-virtual {p0, v0}, LaE1;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    new-instance v0, Landroid/view/KeyEvent;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    invoke-virtual {p0, v0}, LaE1;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    return-void
.end method

.method public final clearMetaKeyStates(I)Z
    .locals 0

    iget-boolean p1, p0, LaE1;->k:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    return p1
.end method

.method public final closeConnection()V
    .locals 4

    iget-object v0, p0, LaE1;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x0

    iput v0, p0, LaE1;->f:I

    iput-boolean v0, p0, LaE1;->k:Z

    iget-object v1, p0, LaE1;->a:LOw2;

    iget-object v1, v1, LOw2;->a:Ljava/lang/Object;

    check-cast v1, LfN0;

    iget-object v1, v1, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    :goto_0
    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final commitCompletion(Landroid/view/inputmethod/CompletionInfo;)Z
    .locals 0

    iget-boolean p1, p0, LaE1;->k:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    return p1
.end method

.method public final commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z
    .locals 0

    iget-boolean p1, p0, LaE1;->k:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    return p1
.end method

.method public final commitCorrection(Landroid/view/inputmethod/CorrectionInfo;)Z
    .locals 0

    iget-boolean p1, p0, LaE1;->k:Z

    if-eqz p1, :cond_0

    iget-boolean p1, p0, LaE1;->b:Z

    :cond_0
    return p1
.end method

.method public final commitText(Ljava/lang/CharSequence;I)Z
    .locals 2

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v1, LBA;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, p2}, LBA;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p0, v1}, LaE1;->a(LfZ;)V

    :cond_0
    return v0
.end method

.method public final deleteSurroundingText(II)Z
    .locals 1

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v0, LUQ;

    invoke-direct {v0, p1, p2}, LUQ;-><init>(II)V

    invoke-virtual {p0, v0}, LaE1;->a(LfZ;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    return v0
.end method

.method public final deleteSurroundingTextInCodePoints(II)Z
    .locals 1

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v0, LVQ;

    invoke-direct {v0, p1, p2}, LVQ;-><init>(II)V

    invoke-virtual {p0, v0}, LaE1;->a(LfZ;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    return v0
.end method

.method public final endBatchEdit()Z
    .locals 1

    invoke-virtual {p0}, LaE1;->b()Z

    move-result v0

    return v0
.end method

.method public final finishComposingText()Z
    .locals 1

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v0, Le80;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, v0}, LaE1;->a(LfZ;)V

    const/4 v0, 0x1

    :cond_0
    return v0
.end method

.method public final getCursorCapsMode(I)I
    .locals 4

    iget-object v0, p0, LaE1;->g:LB82;

    iget-object v1, v0, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget-wide v2, v0, LB82;->b:J

    invoke-static {v2, v3}, Lv92;->f(J)I

    move-result v0

    invoke-static {v1, v0, p1}, Landroid/text/TextUtils;->getCapsMode(Ljava/lang/CharSequence;II)I

    move-result p1

    return p1
.end method

.method public final getExtractedText(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;
    .locals 2

    const/4 v0, 0x1

    and-int/2addr p2, v0

    const/4 v1, 0x0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, LaE1;->i:Z

    if-eqz v0, :cond_2

    if-eqz p1, :cond_1

    iget v1, p1, Landroid/view/inputmethod/ExtractedTextRequest;->token:I

    :cond_1
    iput v1, p0, LaE1;->h:I

    :cond_2
    iget-object p1, p0, LaE1;->g:LB82;

    invoke-static {p1}, Lqh2;->h(LB82;)Landroid/view/inputmethod/ExtractedText;

    move-result-object p1

    return-object p1
.end method

.method public final getHandler()Landroid/os/Handler;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getSelectedText(I)Ljava/lang/CharSequence;
    .locals 2

    iget-object p1, p0, LaE1;->g:LB82;

    iget-wide v0, p1, LB82;->b:J

    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p0, LaE1;->g:LB82;

    invoke-static {p1}, Ls81;->N(LB82;)Lwd;

    move-result-object p1

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    return-object p1
.end method

.method public final getTextAfterCursor(II)Ljava/lang/CharSequence;
    .locals 0

    iget-object p2, p0, LaE1;->g:LB82;

    invoke-static {p2, p1}, Ls81;->P(LB82;I)Lwd;

    move-result-object p1

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    return-object p1
.end method

.method public final getTextBeforeCursor(II)Ljava/lang/CharSequence;
    .locals 0

    iget-object p2, p0, LaE1;->g:LB82;

    invoke-static {p2, p1}, Ls81;->Q(LB82;I)Lwd;

    move-result-object p1

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    return-object p1
.end method

.method public final performContextMenuAction(I)Z
    .locals 2

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    packed-switch p1, :pswitch_data_0

    return v0

    :pswitch_0
    const/16 p1, 0x117

    invoke-virtual {p0, p1}, LaE1;->c(I)V

    return v0

    :pswitch_1
    const/16 p1, 0x116

    invoke-virtual {p0, p1}, LaE1;->c(I)V

    return v0

    :pswitch_2
    const/16 p1, 0x115

    invoke-virtual {p0, p1}, LaE1;->c(I)V

    return v0

    :pswitch_3
    new-instance p1, LeS1;

    iget-object v1, p0, LaE1;->g:LB82;

    iget-object v1, v1, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-direct {p1, v0, v1}, LeS1;-><init>(II)V

    invoke-virtual {p0, p1}, LaE1;->a(LfZ;)V

    :cond_0
    return v0

    :pswitch_data_0
    .packed-switch 0x102001f
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final performEditorAction(I)Z
    .locals 3

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    packed-switch p1, :pswitch_data_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "IME sends unsupported Editor Action: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "RecordingIC"

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    move p1, v0

    goto :goto_0

    :pswitch_0
    const/4 p1, 0x5

    goto :goto_0

    :pswitch_1
    const/4 p1, 0x7

    goto :goto_0

    :pswitch_2
    const/4 p1, 0x6

    goto :goto_0

    :pswitch_3
    const/4 p1, 0x4

    goto :goto_0

    :pswitch_4
    const/4 p1, 0x3

    goto :goto_0

    :pswitch_5
    const/4 p1, 0x2

    :goto_0
    iget-object v1, p0, LaE1;->a:LOw2;

    iget-object v1, v1, LOw2;->a:Ljava/lang/Object;

    check-cast v1, LfN0;

    iget-object v1, v1, LfN0;->d:Lkotlin/jvm/functions/Function1;

    new-instance v2, LYr0;

    invoke-direct {v2, p1}, LYr0;-><init>(I)V

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final performHandwritingGesture(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x22

    if-lt v3, v4, :cond_2c

    new-instance v3, LjV0;

    const/16 v4, 0x16

    invoke-direct {v3, v0, v4}, LjV0;-><init>(Ljava/lang/Object;I)V

    const/4 v4, 0x0

    iget-object v5, v0, LaE1;->c:LeN0;

    const/4 v6, 0x3

    if-eqz v5, :cond_29

    iget-object v7, v5, LeN0;->j:Lwd;

    if-nez v7, :cond_0

    goto/16 :goto_11

    :cond_0
    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_1

    iget-object v8, v8, Lf92;->a:Le92;

    iget-object v8, v8, Le92;->a:LZ82;

    if-eqz v8, :cond_1

    iget-object v8, v8, LZ82;->a:Lwd;

    goto :goto_0

    :cond_1
    move-object v8, v9

    :goto_0
    invoke-virtual {v7, v8}, Lwd;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_2

    goto/16 :goto_11

    :cond_2
    invoke-static/range {p1 .. p1}, Lqg0;->p(Ljava/lang/Object;)Z

    move-result v6

    const-wide v10, 0xffffffffL

    const/16 v8, 0x20

    const/4 v12, 0x1

    iget-object v13, v0, LaE1;->d:Lq82;

    if-eqz v6, :cond_6

    invoke-static/range {p1 .. p1}, Lsj0;->p(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object v6

    invoke-static {v6}, Lqg0;->k(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object v7

    invoke-static {v7}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v7

    invoke-static {v6}, Lqg0;->c(Landroid/view/inputmethod/SelectGesture;)I

    move-result v9

    if-eq v9, v12, :cond_3

    move v9, v4

    goto :goto_1

    :cond_3
    move v9, v12

    :goto_1
    invoke-static {v5, v7, v9}, Lsh0;->H(LeN0;LiE1;I)J

    move-result-wide v14

    invoke-static {v14, v15}, Lv92;->c(J)Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_4
    new-instance v5, LeS1;

    shr-long v6, v14, v8

    long-to-int v6, v6

    and-long v7, v14, v10

    long-to-int v7, v7

    invoke-direct {v5, v6, v7}, LeS1;-><init>(II)V

    invoke-virtual {v3, v5}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v13, :cond_5

    invoke-virtual {v13, v12}, Lq82;->h(Z)V

    :cond_5
    :goto_2
    move v6, v12

    goto/16 :goto_11

    :cond_6
    invoke-static/range {p1 .. p1}, Lsj0;->B(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-static/range {p1 .. p1}, Lsj0;->j(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object v6

    invoke-static {v6}, Lsj0;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result v8

    if-eq v8, v12, :cond_7

    move v8, v4

    goto :goto_3

    :cond_7
    move v8, v12

    :goto_3
    invoke-static {v6}, Lsj0;->h(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object v9

    invoke-static {v9}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v9

    invoke-static {v5, v9, v8}, Lsh0;->H(LeN0;LiE1;I)J

    move-result-wide v9

    invoke-static {v9, v10}, Lv92;->c(J)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_8
    if-ne v8, v12, :cond_9

    move v5, v12

    goto :goto_4

    :cond_9
    move v5, v4

    :goto_4
    invoke-static {v9, v10, v7, v5, v3}, Lrh0;->H(JLwd;ZLjV0;)V

    goto :goto_2

    :cond_a
    invoke-static/range {p1 .. p1}, Lsj0;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-static/range {p1 .. p1}, Lsj0;->q(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object v6

    invoke-static {v6}, Lsj0;->i(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v7

    invoke-static {v7}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v7

    invoke-static {v6}, Lsj0;->y(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v9

    invoke-static {v9}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v9

    invoke-static {v6}, Lqg0;->d(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result v14

    if-eq v14, v12, :cond_b

    move v14, v4

    goto :goto_5

    :cond_b
    move v14, v12

    :goto_5
    invoke-static {v5, v7, v9, v14}, Lsh0;->i(LeN0;LiE1;LiE1;I)J

    move-result-wide v14

    invoke-static {v14, v15}, Lv92;->c(J)Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_c
    new-instance v5, LeS1;

    shr-long v6, v14, v8

    long-to-int v6, v6

    and-long v7, v14, v10

    long-to-int v7, v7

    invoke-direct {v5, v6, v7}, LeS1;-><init>(II)V

    invoke-virtual {v3, v5}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v13, :cond_5

    invoke-virtual {v13, v12}, Lq82;->h(Z)V

    goto/16 :goto_2

    :cond_d
    invoke-static/range {p1 .. p1}, Lsj0;->D(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-static/range {p1 .. p1}, Lsj0;->k(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object v6

    invoke-static {v6}, Lsj0;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result v8

    if-eq v8, v12, :cond_e

    move v8, v4

    goto :goto_6

    :cond_e
    move v8, v12

    :goto_6
    invoke-static {v6}, Lqg0;->j(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v9

    invoke-static {v9}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v9

    invoke-static {v6}, Lqg0;->u(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v10

    invoke-static {v10}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v10

    invoke-static {v5, v9, v10, v8}, Lsh0;->i(LeN0;LiE1;LiE1;I)J

    move-result-wide v9

    invoke-static {v9, v10}, Lv92;->c(J)Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_f
    if-ne v8, v12, :cond_10

    move v5, v12

    goto :goto_7

    :cond_10
    move v5, v4

    :goto_7
    invoke-static {v9, v10, v7, v5, v3}, Lrh0;->H(JLwd;ZLjV0;)V

    goto/16 :goto_2

    :cond_11
    invoke-static/range {p1 .. p1}, Lsj0;->A(Ljava/lang/Object;)Z

    move-result v6

    const/4 v10, 0x2

    iget-object v11, v0, LaE1;->e:LBn2;

    const/4 v13, -0x1

    if-eqz v6, :cond_1a

    invoke-static/range {p1 .. p1}, Lsj0;->n(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    move-result-object v6

    if-nez v11, :cond_12

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_12
    invoke-static {v6}, Lsj0;->f(Landroid/view/inputmethod/JoinOrSplitGesture;)Landroid/graphics/PointF;

    move-result-object v9

    invoke-static {v9}, Lsh0;->l(Landroid/graphics/PointF;)J

    move-result-wide v14

    invoke-static {v5, v14, v15, v11}, Lsh0;->h(LeN0;JLBn2;)I

    move-result v9

    if-eq v9, v13, :cond_19

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    if-eqz v5, :cond_13

    iget-object v5, v5, Lf92;->a:Le92;

    invoke-static {v5, v9}, Lsh0;->j(Le92;I)Z

    move-result v5

    if-ne v5, v12, :cond_13

    goto :goto_b

    :cond_13
    move v5, v9

    :goto_8
    if-lez v5, :cond_15

    invoke-static {v7, v5}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v6

    invoke-static {v6}, Lsh0;->M(I)Z

    move-result v11

    if-nez v11, :cond_14

    goto :goto_9

    :cond_14
    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    sub-int/2addr v5, v6

    goto :goto_8

    :cond_15
    :goto_9
    iget-object v6, v7, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-ge v9, v6, :cond_17

    invoke-static {v7, v9}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    invoke-static {v6}, Lsh0;->M(I)Z

    move-result v11

    if-nez v11, :cond_16

    goto :goto_a

    :cond_16
    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr v9, v6

    goto :goto_9

    :cond_17
    :goto_a
    invoke-static {v5, v9}, Lbv2;->g(II)J

    move-result-wide v5

    invoke-static {v5, v6}, Lv92;->c(J)Z

    move-result v9

    if-eqz v9, :cond_18

    shr-long/2addr v5, v8

    long-to-int v5, v5

    new-instance v6, LeS1;

    invoke-direct {v6, v5, v5}, LeS1;-><init>(II)V

    new-instance v5, LBA;

    const-string v7, " "

    invoke-direct {v5, v7, v12}, LBA;-><init>(Ljava/lang/String;I)V

    new-array v7, v10, [LfZ;

    aput-object v6, v7, v4

    aput-object v5, v7, v12

    new-instance v5, Ltj0;

    invoke-direct {v5, v7}, Ltj0;-><init>([LfZ;)V

    invoke-virtual {v3, v5}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_2

    :cond_18
    invoke-static {v5, v6, v7, v4, v3}, Lrh0;->H(JLwd;ZLjV0;)V

    goto/16 :goto_2

    :cond_19
    :goto_b
    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_1a
    invoke-static/range {p1 .. p1}, Lsj0;->w(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1e

    invoke-static/range {p1 .. p1}, Lsj0;->m(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    move-result-object v6

    if-nez v11, :cond_1b

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_1b
    invoke-static {v6}, Lsj0;->e(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    move-result-object v7

    invoke-static {v7}, Lsh0;->l(Landroid/graphics/PointF;)J

    move-result-wide v7

    invoke-static {v5, v7, v8, v11}, Lsh0;->h(LeN0;JLBn2;)I

    move-result v7

    if-eq v7, v13, :cond_1d

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    if-eqz v5, :cond_1c

    iget-object v5, v5, Lf92;->a:Le92;

    invoke-static {v5, v7}, Lsh0;->j(Le92;I)Z

    move-result v5

    if-ne v5, v12, :cond_1c

    goto :goto_c

    :cond_1c
    invoke-static {v6}, Lsj0;->t(Landroid/view/inputmethod/InsertGesture;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, LeS1;

    invoke-direct {v6, v7, v7}, LeS1;-><init>(II)V

    new-instance v7, LBA;

    invoke-direct {v7, v5, v12}, LBA;-><init>(Ljava/lang/String;I)V

    new-array v5, v10, [LfZ;

    aput-object v6, v5, v4

    aput-object v7, v5, v12

    new-instance v6, Ltj0;

    invoke-direct {v6, v5}, Ltj0;-><init>([LfZ;)V

    invoke-virtual {v3, v6}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_2

    :cond_1d
    :goto_c
    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v5

    invoke-static {v5, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_1e
    invoke-static/range {p1 .. p1}, Lsj0;->z(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_28

    invoke-static/range {p1 .. p1}, Lsj0;->o(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    move-result-object v6

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v14

    if-eqz v14, :cond_1f

    iget-object v9, v14, Lf92;->a:Le92;

    :cond_1f
    invoke-static {v6}, Lsj0;->g(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    move-result-object v14

    invoke-static {v14}, Lsh0;->l(Landroid/graphics/PointF;)J

    move-result-wide v14

    invoke-static {v6}, Lsj0;->x(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    move-result-object v16

    move-object/from16 v18, v5

    invoke-static/range {v16 .. v16}, Lsh0;->l(Landroid/graphics/PointF;)J

    move-result-wide v4

    move/from16 v16, v8

    invoke-virtual/range {v18 .. v18}, LeN0;->c()LYI0;

    move-result-object v8

    if-eqz v9, :cond_24

    iget-object v9, v9, Le92;->b:LS21;

    if-nez v8, :cond_20

    goto :goto_e

    :cond_20
    invoke-interface {v8, v14, v15}, LYI0;->y(J)J

    move-result-wide v14

    invoke-interface {v8, v4, v5}, LYI0;->y(J)J

    move-result-wide v4

    invoke-static {v9, v14, v15, v11}, Lsh0;->F(LS21;JLBn2;)I

    move-result v8

    invoke-static {v9, v4, v5, v11}, Lsh0;->F(LS21;JLBn2;)I

    move-result v11

    if-ne v8, v13, :cond_21

    if-ne v11, v13, :cond_23

    sget-wide v4, Lv92;->b:J

    goto :goto_f

    :cond_21
    if-ne v11, v13, :cond_22

    goto :goto_d

    :cond_22
    invoke-static {v8, v11}, Ljava/lang/Math;->min(II)I

    move-result v8

    :goto_d
    move v11, v8

    :cond_23
    invoke-virtual {v9, v11}, LS21;->f(I)F

    move-result v8

    invoke-virtual {v9, v11}, LS21;->b(I)F

    move-result v11

    add-float/2addr v11, v8

    int-to-float v8, v10

    div-float/2addr v11, v8

    new-instance v8, LiE1;

    shr-long v14, v14, v16

    long-to-int v14, v14

    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v15

    shr-long v4, v4, v16

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-static {v15, v5}, Ljava/lang/Math;->min(FF)F

    move-result v5

    const p1, 0x3dcccccd    # 0.1f

    sub-float v15, v11, p1

    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v14

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {v14, v4}, Ljava/lang/Math;->max(FF)F

    move-result v4

    add-float v11, v11, p1

    invoke-direct {v8, v5, v15, v4, v11}, LiE1;-><init>(FFFF)V

    sget-object v4, Lbz2;->j:LqP1;

    const/4 v5, 0x0

    invoke-virtual {v9, v8, v5, v4}, LS21;->h(LiE1;ILqP1;)J

    move-result-wide v8

    move-wide v4, v8

    goto :goto_f

    :cond_24
    :goto_e
    sget-wide v4, Lv92;->b:J

    :goto_f
    invoke-static {v4, v5}, Lv92;->c(J)Z

    move-result v8

    if-eqz v8, :cond_25

    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v4

    invoke-static {v4, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto/16 :goto_11

    :cond_25
    new-instance v8, LWE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput v13, v8, LWE1;->a:I

    new-instance v9, LWE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iput v13, v9, LWE1;->a:I

    invoke-static {v4, v5}, Lv92;->f(J)I

    move-result v11

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v14

    invoke-virtual {v7, v11, v14}, Lwd;->b(II)Lwd;

    move-result-object v7

    iget-object v7, v7, Lwd;->b:Ljava/lang/String;

    new-instance v11, LcG1;

    const-string v14, "\\s+"

    invoke-direct {v11, v14}, LcG1;-><init>(Ljava/lang/String;)V

    new-instance v14, LS;

    const/16 v15, 0xd

    invoke-direct {v14, v15, v8, v9}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v11, v7, v14}, LcG1;->e(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object v7

    iget v8, v8, LWE1;->a:I

    if-eq v8, v13, :cond_27

    iget v11, v9, LWE1;->a:I

    if-ne v11, v13, :cond_26

    goto :goto_10

    :cond_26
    shr-long v13, v4, v16

    long-to-int v6, v13

    add-int v13, v6, v8

    add-int/2addr v6, v11

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v11

    invoke-static {v4, v5}, Lv92;->d(J)I

    move-result v4

    iget v5, v9, LWE1;->a:I

    sub-int/2addr v4, v5

    sub-int/2addr v11, v4

    invoke-virtual {v7, v8, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    const-string v5, "substring(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, LeS1;

    invoke-direct {v5, v13, v6}, LeS1;-><init>(II)V

    new-instance v6, LBA;

    invoke-direct {v6, v4, v12}, LBA;-><init>(Ljava/lang/String;I)V

    new-array v4, v10, [LfZ;

    const/16 v17, 0x0

    aput-object v5, v4, v17

    aput-object v6, v4, v12

    new-instance v5, Ltj0;

    invoke-direct {v5, v4}, Ltj0;-><init>([LfZ;)V

    invoke-virtual {v3, v5}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_2

    :cond_27
    :goto_10
    invoke-static {v6}, Lsj0;->l(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v4

    invoke-static {v4, v3}, Lrh0;->u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I

    move-result v6

    goto :goto_11

    :cond_28
    move v6, v10

    :cond_29
    :goto_11
    if-nez v2, :cond_2a

    goto :goto_12

    :cond_2a
    if-eqz v1, :cond_2b

    new-instance v3, LAe;

    const/4 v5, 0x0

    invoke-direct {v3, v2, v6, v5}, LAe;-><init>(Ljava/lang/Object;II)V

    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_2b
    invoke-interface {v2, v6}, Ljava/util/function/IntConsumer;->accept(I)V

    :cond_2c
    :goto_12
    return-void
.end method

.method public final performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 0

    iget-boolean p1, p0, LaE1;->k:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    :cond_0
    return p1
.end method

.method public final previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z
    .locals 7

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    const/4 v2, 0x0

    if-lt v0, v1, :cond_14

    iget-object v0, p0, LaE1;->c:LeN0;

    if-eqz v0, :cond_14

    iget-object v1, v0, LeN0;->j:Lwd;

    if-nez v1, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v3, v3, Lf92;->a:Le92;

    iget-object v3, v3, Le92;->a:LZ82;

    if-eqz v3, :cond_1

    iget-object v3, v3, LZ82;->a:Lwd;

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v1, v3}, Lwd;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_6

    :cond_2
    invoke-static {p1}, Lqg0;->p(Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, p0, LaE1;->d:Lq82;

    const/4 v4, 0x1

    if-eqz v1, :cond_6

    invoke-static {p1}, Lsj0;->p(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object p1

    if-eqz v3, :cond_12

    invoke-static {p1}, Lqg0;->k(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v1

    invoke-static {p1}, Lqg0;->c(Landroid/view/inputmethod/SelectGesture;)I

    move-result p1

    if-eq p1, v4, :cond_3

    move p1, v2

    goto :goto_1

    :cond_3
    move p1, v4

    :goto_1
    invoke-static {v0, v1, p1}, Lsh0;->H(LeN0;LiE1;I)J

    move-result-wide v0

    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_4

    invoke-virtual {p1, v0, v1}, LeN0;->f(J)V

    :cond_4
    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_5

    sget-wide v5, Lv92;->b:J

    invoke-virtual {p1, v5, v6}, LeN0;->e(J)V

    :cond_5
    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result p1

    if-nez p1, :cond_12

    invoke-virtual {v3, v2}, Lq82;->t(Z)V

    sget-object p1, Loj0;->a:Loj0;

    invoke-virtual {v3, p1}, Lq82;->q(Loj0;)V

    goto/16 :goto_5

    :cond_6
    invoke-static {p1}, Lsj0;->B(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-static {p1}, Lsj0;->j(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object p1

    if-eqz v3, :cond_12

    invoke-static {p1}, Lsj0;->h(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v1

    invoke-static {p1}, Lsj0;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result p1

    if-eq p1, v4, :cond_7

    move p1, v2

    goto :goto_2

    :cond_7
    move p1, v4

    :goto_2
    invoke-static {v0, v1, p1}, Lsh0;->H(LeN0;LiE1;I)J

    move-result-wide v0

    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_8

    invoke-virtual {p1, v0, v1}, LeN0;->e(J)V

    :cond_8
    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_9

    sget-wide v5, Lv92;->b:J

    invoke-virtual {p1, v5, v6}, LeN0;->f(J)V

    :cond_9
    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result p1

    if-nez p1, :cond_12

    invoke-virtual {v3, v2}, Lq82;->t(Z)V

    sget-object p1, Loj0;->a:Loj0;

    invoke-virtual {v3, p1}, Lq82;->q(Loj0;)V

    goto/16 :goto_5

    :cond_a
    invoke-static {p1}, Lsj0;->C(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-static {p1}, Lsj0;->q(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object p1

    if-eqz v3, :cond_12

    invoke-static {p1}, Lsj0;->i(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v1

    invoke-static {p1}, Lsj0;->y(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v5

    invoke-static {v5}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v5

    invoke-static {p1}, Lqg0;->d(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result p1

    if-eq p1, v4, :cond_b

    move p1, v2

    goto :goto_3

    :cond_b
    move p1, v4

    :goto_3
    invoke-static {v0, v1, v5, p1}, Lsh0;->i(LeN0;LiE1;LiE1;I)J

    move-result-wide v0

    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_c

    invoke-virtual {p1, v0, v1}, LeN0;->f(J)V

    :cond_c
    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_d

    sget-wide v5, Lv92;->b:J

    invoke-virtual {p1, v5, v6}, LeN0;->e(J)V

    :cond_d
    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result p1

    if-nez p1, :cond_12

    invoke-virtual {v3, v2}, Lq82;->t(Z)V

    sget-object p1, Loj0;->a:Loj0;

    invoke-virtual {v3, p1}, Lq82;->q(Loj0;)V

    goto :goto_5

    :cond_e
    invoke-static {p1}, Lsj0;->D(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-static {p1}, Lsj0;->k(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object p1

    if-eqz v3, :cond_12

    invoke-static {p1}, Lqg0;->j(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v1

    invoke-static {p1}, Lqg0;->u(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v5

    invoke-static {v5}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v5

    invoke-static {p1}, Lsj0;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result p1

    if-eq p1, v4, :cond_f

    move p1, v2

    goto :goto_4

    :cond_f
    move p1, v4

    :goto_4
    invoke-static {v0, v1, v5, p1}, Lsh0;->i(LeN0;LiE1;LiE1;I)J

    move-result-wide v0

    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_10

    invoke-virtual {p1, v0, v1}, LeN0;->e(J)V

    :cond_10
    iget-object p1, v3, Lq82;->d:LeN0;

    if-eqz p1, :cond_11

    sget-wide v5, Lv92;->b:J

    invoke-virtual {p1, v5, v6}, LeN0;->f(J)V

    :cond_11
    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result p1

    if-nez p1, :cond_12

    invoke-virtual {v3, v2}, Lq82;->t(Z)V

    sget-object p1, Loj0;->a:Loj0;

    invoke-virtual {v3, p1}, Lq82;->q(Loj0;)V

    :cond_12
    :goto_5
    if-eqz p2, :cond_13

    new-instance p1, LPB;

    const/4 v0, 0x1

    invoke-direct {p1, v3, v0}, LPB;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    :cond_13
    return v4

    :cond_14
    :goto_6
    return v2
.end method

.method public final reportFullscreenMode(Z)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final requestCursorUpdates(I)Z
    .locals 9

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_a

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/lit8 v3, p1, 0x2

    if-eqz v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x21

    if-lt v4, v5, :cond_8

    and-int/lit8 v5, p1, 0x10

    if-eqz v5, :cond_2

    move v5, v2

    goto :goto_2

    :cond_2
    move v5, v1

    :goto_2
    and-int/lit8 v6, p1, 0x8

    if-eqz v6, :cond_3

    move v6, v2

    goto :goto_3

    :cond_3
    move v6, v1

    :goto_3
    and-int/lit8 v7, p1, 0x4

    if-eqz v7, :cond_4

    move v7, v2

    goto :goto_4

    :cond_4
    move v7, v1

    :goto_4
    const/16 v8, 0x22

    if-lt v4, v8, :cond_5

    and-int/lit8 p1, p1, 0x20

    if-eqz p1, :cond_5

    move v1, v2

    :cond_5
    if-nez v5, :cond_7

    if-nez v6, :cond_7

    if-nez v7, :cond_7

    if-nez v1, :cond_7

    if-lt v4, v8, :cond_6

    move p1, v2

    move v1, p1

    :goto_5
    move v5, v1

    :goto_6
    move v6, v5

    goto :goto_7

    :cond_6
    move p1, v1

    move v1, v2

    goto :goto_5

    :cond_7
    move p1, v1

    move v1, v7

    goto :goto_7

    :cond_8
    move p1, v1

    move v5, v2

    goto :goto_6

    :goto_7
    iget-object v4, p0, LaE1;->a:LOw2;

    iget-object v4, v4, LOw2;->a:Ljava/lang/Object;

    check-cast v4, LfN0;

    iget-object v4, v4, LfN0;->m:LZM0;

    iget-object v7, v4, LZM0;->c:Ljava/lang/Object;

    monitor-enter v7

    :try_start_0
    iput-boolean v5, v4, LZM0;->f:Z

    iput-boolean v6, v4, LZM0;->g:Z

    iput-boolean v1, v4, LZM0;->h:Z

    iput-boolean p1, v4, LZM0;->i:Z

    if-eqz v0, :cond_9

    iput-boolean v2, v4, LZM0;->e:Z

    iget-object p1, v4, LZM0;->j:LB82;

    if-eqz p1, :cond_9

    invoke-virtual {v4}, LZM0;->a()V

    goto :goto_8

    :catchall_0
    move-exception p1

    goto :goto_9

    :cond_9
    :goto_8
    iput-boolean v3, v4, LZM0;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v7

    return v2

    :goto_9
    monitor-exit v7

    throw p1

    :cond_a
    return v0
.end method

.method public final sendKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LaE1;->a:LOw2;

    iget-object v0, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, LfN0;

    iget-object v0, v0, LfN0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/BaseInputConnection;

    invoke-virtual {v0, p1}, Landroid/view/inputmethod/BaseInputConnection;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    return v0
.end method

.method public final setComposingRegion(II)Z
    .locals 2

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v1, LbS1;

    invoke-direct {v1, p1, p2}, LbS1;-><init>(II)V

    invoke-virtual {p0, v1}, LaE1;->a(LfZ;)V

    :cond_0
    return v0
.end method

.method public final setComposingText(Ljava/lang/CharSequence;I)Z
    .locals 2

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v1, LcS1;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, p2}, LcS1;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p0, v1}, LaE1;->a(LfZ;)V

    :cond_0
    return v0
.end method

.method public final setSelection(II)Z
    .locals 1

    iget-boolean v0, p0, LaE1;->k:Z

    if-eqz v0, :cond_0

    new-instance v0, LeS1;

    invoke-direct {v0, p1, p2}, LeS1;-><init>(II)V

    invoke-virtual {p0, v0}, LaE1;->a(LfZ;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    return v0
.end method
