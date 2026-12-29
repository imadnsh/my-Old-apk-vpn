.class public final Lst0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lst0$a;
    }
.end annotation


# static fields
.field public static final w:I

.field public static final x:I


# instance fields
.field public a:Landroid/webkit/WebView;

.field public final b:Lct0;

.field public final c:Z

.field public final d:Z

.field public e:LKc1;

.field public f:Landroid/app/Activity;

.field public g:I

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:LVr2$c;

.field public final m:D

.field public final n:Z

.field public o:Z

.field public p:Z

.field public q:Landroid/widget/RelativeLayout;

.field public r:LAW;

.field public s:LZr2;

.field public t:Z

.field public u:Z

.field public final v:Lst0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lst0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lst0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string v0, "#BB000000"

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    sput v0, Lst0;->w:I

    sget-object v0, Lip2;->a:Lip2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x4

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    sput v0, Lst0;->x:I

    return-void
.end method

.method public constructor <init>(Landroid/webkit/WebView;Lct0;ZZ)V
    .locals 3

    const-string v0, "messageContent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p2, Lct0;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lst0;->a:Landroid/webkit/WebView;

    iput-object p2, p0, Lst0;->b:Lct0;

    iput-boolean p3, p0, Lst0;->c:Z

    iput-boolean p4, p0, Lst0;->d:Z

    iget p1, p2, Lct0;->g:I

    iput p1, p0, Lst0;->g:I

    sget-object p1, Lip2;->a:Lip2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x18

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    iput p3, p0, Lst0;->h:I

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    iput p3, p0, Lst0;->i:I

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    iput p3, p0, Lst0;->j:I

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    iput p3, p0, Lst0;->k:I

    iget-object p3, p2, Lct0;->e:LVr2$c;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object p3, p0, Lst0;->l:LVr2$c;

    iget-object p4, p2, Lct0;->f:Ljava/lang/Double;

    if-nez p4, :cond_0

    const-wide/16 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    :goto_0
    iput-wide v1, p0, Lst0;->m:D

    sget-object p4, LWr2;->a:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    aget p3, p4, p3

    const/4 p4, 0x0

    const/4 v1, 0x1

    if-eq p3, v1, :cond_1

    const/4 v2, 0x2

    if-eq p3, v2, :cond_1

    move p3, p4

    goto :goto_1

    :cond_1
    move p3, v1

    :goto_1
    xor-int/2addr p3, v1

    iput-boolean p3, p0, Lst0;->n:Z

    new-instance p3, Lst0$b;

    invoke-direct {p3, p0}, Lst0$b;-><init>(Lst0;)V

    iput-object p3, p0, Lst0;->v:Lst0$b;

    iget-boolean p2, p2, Lct0;->c:Z

    if-eqz v0, :cond_2

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    goto :goto_2

    :cond_2
    move p3, p4

    :goto_2
    iput p3, p0, Lst0;->j:I

    if-eqz v0, :cond_3

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    goto :goto_3

    :cond_3
    move p3, p4

    :goto_3
    iput p3, p0, Lst0;->k:I

    if-eqz p2, :cond_4

    invoke-static {p1}, Lip2;->a(I)I

    move-result p3

    goto :goto_4

    :cond_4
    move p3, p4

    :goto_4
    iput p3, p0, Lst0;->h:I

    if-eqz p2, :cond_5

    invoke-static {p1}, Lip2;->a(I)I

    move-result p4

    :cond_5
    iput p4, p0, Lst0;->i:I

    return-void
.end method

.method public static final a(Lst0;LAF;)Ljava/lang/Object;
    .locals 11

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LBt0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LBt0;

    iget v1, v0, LBt0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBt0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LBt0;

    invoke-direct {v0, p0, p1}, LBt0;-><init>(Lst0;LyF;)V

    :goto_0
    iget-object p1, v0, LBt0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LBt0;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v6, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, LBt0;->f:Lst0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LBt0;->f:Lst0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v7, p0, Lst0;->m:D

    const-wide/16 v9, 0x0

    cmpg-double p1, v7, v9

    if-lez p1, :cond_a

    iget-boolean p1, p0, Lst0;->t:Z

    if-eqz p1, :cond_4

    goto :goto_4

    :cond_4
    iput-boolean v6, p0, Lst0;->t:Z

    double-to-long v7, v7

    const/16 p1, 0x3e8

    int-to-long v9, p1

    mul-long/2addr v7, v9

    iput-object p0, v0, LBt0;->f:Lst0;

    iput v6, v0, LBt0;->i:I

    invoke-static {v7, v8, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    iget-boolean p1, p0, Lst0;->u:Z

    if-eqz p1, :cond_6

    iput-boolean v3, p0, Lst0;->u:Z

    return-object v5

    :cond_6
    iget-object p1, p0, Lst0;->s:LZr2;

    if-eqz p1, :cond_7

    iget-object p1, p1, LZr2;->b:LVr2;

    iget-object v2, p1, LVr2;->d:LEm0;

    iget-object p1, p1, LVr2;->a:LYs0;

    check-cast v2, LRl0;

    new-instance v7, LPl0;

    invoke-direct {v7, p1}, LPl0;-><init>(LYs0;)V

    invoke-virtual {v2, v7}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_7
    iget-object p1, p0, Lst0;->f:Landroid/app/Activity;

    if-eqz p1, :cond_9

    iput-object p0, v0, LBt0;->f:Lst0;

    iput v4, v0, LBt0;->i:I

    invoke-virtual {p0, v0}, Lst0;->e(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_2
    return-object v1

    :cond_8
    :goto_3
    iput-boolean v3, p0, Lst0;->t:Z

    return-object v5

    :cond_9
    iput-boolean v6, p0, Lst0;->o:Z

    :cond_a
    :goto_4
    return-object v5
.end method

.method public static b(Landroid/widget/RelativeLayout;IILut0;)Landroid/animation/ValueAnimator;
    .locals 3

    sget-object v0, Lse1;->a:Lse1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/animation/ValueAnimator;

    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    const/16 v1, 0x190

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    filled-new-array {p1, p2}, [I

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    new-instance p1, Landroid/animation/ArgbEvaluator;

    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    new-instance p1, LXP;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LXP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    if-eqz p3, :cond_0

    invoke-virtual {v0, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public final c(ILVr2$c;Z)LAW$b;
    .locals 5

    new-instance v0, LAW$b;

    invoke-direct {v0}, LAW$b;-><init>()V

    iget v1, p0, Lst0;->i:I

    iput v1, v0, LAW$b;->d:I

    iget v1, p0, Lst0;->j:I

    iput v1, v0, LAW$b;->b:I

    iput-boolean p3, v0, LAW$b;->g:Z

    iput p1, v0, LAW$b;->e:I

    invoke-virtual {p0}, Lst0;->g()I

    sget-object p3, Ltt0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget p3, p3, v1

    sget v1, Lst0;->x:I

    const/4 v2, 0x1

    if-eq p3, v2, :cond_3

    const/4 v3, 0x2

    if-eq p3, v3, :cond_2

    const/4 v4, 0x3

    if-eq p3, v4, :cond_1

    const/4 p1, 0x4

    if-eq p3, p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lst0;->g()I

    move-result p1

    iget p3, p0, Lst0;->k:I

    iget v4, p0, Lst0;->j:I

    add-int/2addr p3, v4

    sub-int/2addr p1, p3

    iput p1, v0, LAW$b;->e:I

    invoke-virtual {p0}, Lst0;->g()I

    move-result p3

    div-int/2addr p3, v3

    div-int/2addr p1, v3

    sub-int/2addr p3, p1

    add-int/2addr v1, p3

    iput v1, v0, LAW$b;->c:I

    iput p3, v0, LAW$b;->b:I

    iput p3, v0, LAW$b;->a:I

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lst0;->g()I

    move-result p3

    div-int/2addr p3, v3

    div-int/2addr p1, v3

    sub-int/2addr p3, p1

    add-int/2addr v1, p3

    iput v1, v0, LAW$b;->c:I

    iput p3, v0, LAW$b;->b:I

    iput p3, v0, LAW$b;->a:I

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lst0;->g()I

    move-result p3

    sub-int/2addr p3, p1

    iput p3, v0, LAW$b;->a:I

    iget p1, p0, Lst0;->k:I

    add-int/2addr p1, v1

    iput p1, v0, LAW$b;->c:I

    goto :goto_0

    :cond_3
    iget p1, p0, Lst0;->j:I

    sub-int/2addr p1, v1

    iput p1, v0, LAW$b;->c:I

    :goto_0
    sget-object p1, LVr2$c;->TOP_BANNER:LVr2$c;

    if-ne p2, p1, :cond_4

    const/4 v2, 0x0

    :cond_4
    iput v2, v0, LAW$b;->f:I

    return-object v0
.end method

.method public final d(Landroid/app/Activity;LAF;)Ljava/lang/Object;
    .locals 13

    instance-of v3, p2, Lwt0;

    if-eqz v3, :cond_0

    move-object v3, p2

    check-cast v3, Lwt0;

    iget v4, v3, Lwt0;->j:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lwt0;->j:I

    :goto_0
    move-object v7, v3

    goto :goto_1

    :cond_0
    new-instance v3, Lwt0;

    invoke-direct {v3, p0, p2}, Lwt0;-><init>(Lst0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v7, Lwt0;->h:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v3, v7, Lwt0;->j:I

    const/4 v4, 0x0

    sget-object v9, LTi2;->a:LTi2;

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v10, 0x1

    if-eqz v3, :cond_4

    if-eq v3, v10, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v7, Lwt0;->g:Landroid/app/Activity;

    iget-object v3, v7, Lwt0;->f:Lst0;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v9

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/onesignal/common/AndroidUtils;->f(Landroid/app/Activity;)Z

    move-result v2

    if-eqz v2, :cond_b

    iget-object v2, p0, Lst0;->q:Landroid/widget/RelativeLayout;

    if-nez v2, :cond_b

    iput v10, v7, Lwt0;->j:I

    iput-object p1, p0, Lst0;->f:Landroid/app/Activity;

    new-instance v2, Landroid/widget/RelativeLayout$LayoutParams;

    iget v0, p0, Lst0;->g:I

    const/4 v3, -0x1

    invoke-direct {v2, v3, v0}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v0, 0xd

    invoke-virtual {v2, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    iget-boolean v11, p0, Lst0;->n:Z

    iget-object v12, p0, Lst0;->l:LVr2$c;

    if-eqz v11, :cond_8

    new-instance v4, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v4, v3, v3}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    sget-object v3, Ltt0;->a:[I

    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    aget v3, v3, v11

    const/16 v11, 0xe

    if-eq v3, v10, :cond_7

    if-eq v3, v6, :cond_6

    if-eq v3, v5, :cond_5

    const/4 v5, 0x4

    if-eq v3, v5, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v4, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_2

    :cond_6
    const/16 v0, 0xc

    invoke-virtual {v4, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v4, v11}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_2

    :cond_7
    const/16 v0, 0xa

    invoke-virtual {v4, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v4, v11}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    :cond_8
    :goto_2
    move-object v3, v4

    iget v0, p0, Lst0;->g:I

    iget-boolean v4, p0, Lst0;->c:Z

    invoke-virtual {p0, v0, v12, v4}, Lst0;->c(ILVr2$c;Z)LAW$b;

    move-result-object v4

    sget-object v0, LJU;->a:LAP;

    sget-object v10, LlV0;->a:Lqj0;

    new-instance v0, LAt0;

    const/4 v6, 0x0

    move-object v1, p0

    move-object v5, v12

    invoke-direct/range {v0 .. v6}, LAt0;-><init>(Lst0;Landroid/widget/RelativeLayout$LayoutParams;Landroid/widget/RelativeLayout$LayoutParams;LAW$b;LVr2$c;LyF;)V

    invoke-static {v10, v0, v7}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_9

    goto :goto_3

    :cond_9
    move-object v0, v9

    :goto_3
    if-ne v0, v8, :cond_a

    goto :goto_4

    :cond_a
    move-object v0, v9

    :goto_4
    if-ne v0, v8, :cond_d

    goto :goto_6

    :cond_b
    iput-object p0, v7, Lwt0;->f:Lst0;

    iput-object p1, v7, Lwt0;->g:Landroid/app/Activity;

    iput v6, v7, Lwt0;->j:I

    const-wide/16 v2, 0xc8

    invoke-static {v2, v3, v7}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v8, :cond_c

    goto :goto_6

    :cond_c
    move-object v3, p0

    move-object v0, p1

    :goto_5
    iput-object v4, v7, Lwt0;->f:Lst0;

    iput-object v4, v7, Lwt0;->g:Landroid/app/Activity;

    iput v5, v7, Lwt0;->j:I

    invoke-virtual {v3, v0, v7}, Lst0;->d(Landroid/app/Activity;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_d

    :goto_6
    return-object v8

    :cond_d
    return-object v9
.end method

.method public final e(LAF;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lst0;->r:LAW;

    sget-object v1, LTi2;->a:LTi2;

    if-nez v0, :cond_0

    const-string p1, "No host presenter to trigger dismiss animation, counting as dismissed already"

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v0, p0, Lst0;->q:Landroid/widget/RelativeLayout;

    iput-object v0, p0, Lst0;->r:LAW;

    iput-object v0, p0, Lst0;->a:Landroid/webkit/WebView;

    return-object v1

    :cond_0
    const/4 v2, 0x1

    iput-boolean v2, v0, LAW;->c:Z

    iget-object v2, v0, LAW;->b:LDn2;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v3

    iget-object v4, v0, LAW;->d:LAW$b;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget v4, v4, LAW$b;->i:I

    invoke-virtual {v2, v0, v3, v4}, LDn2;->r(Landroid/view/View;II)Z

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    invoke-virtual {p0, p1}, Lst0;->f(LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final f(LAF;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v1, Lxt0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lxt0;-><init>(Lst0;LyF;)V

    invoke-static {v0, v1, p1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final g()I
    .locals 2

    sget-object v0, Lip2;->a:Lip2;

    iget-object v1, p0, Lst0;->f:Landroid/app/Activity;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lip2;->c(Landroid/app/Activity;)I

    move-result v0

    return v0
.end method

.method public final h()V
    .locals 3

    const-string v0, "InAppMessageView.removeAllViews()"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lst0;->e:LKc1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v2, v0, LKc1;->b:Ljava/lang/Boolean;

    :goto_0
    iget-boolean v0, p0, Lst0;->t:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lst0;->u:Z

    :cond_1
    iget-object v0, p0, Lst0;->r:LAW;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    :cond_2
    iget-object v0, p0, Lst0;->e:LKc1;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LKc1;->dismiss()V

    :cond_3
    iput-object v1, p0, Lst0;->q:Landroid/widget/RelativeLayout;

    iput-object v1, p0, Lst0;->r:LAW;

    iput-object v1, p0, Lst0;->a:Landroid/webkit/WebView;

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessageView{currentActivity="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lst0;->f:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pageWidth=-1, pageHeight="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lst0;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", displayDuration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lst0;->m:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", hasBackground="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lst0;->n:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", shouldDismissWhenActive="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lst0;->o:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isDragging="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lst0;->p:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", disableDragDismiss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lst0;->c:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", displayLocation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lst0;->l:LVr2$c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", webView="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lst0;->a:Landroid/webkit/WebView;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
