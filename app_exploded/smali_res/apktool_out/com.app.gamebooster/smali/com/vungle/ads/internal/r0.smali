.class public final Lcom/vungle/ads/internal/r0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lcom/vungle/ads/internal/model/m0;

.field public final c:Lcom/vungle/ads/internal/n0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "{{{req_width}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->d:Ljava/lang/String;

    const-string v0, "{{{req_height}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->e:Ljava/lang/String;

    const-string v0, "{{{width}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->f:Ljava/lang/String;

    const-string v0, "{{{height}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->g:Ljava/lang/String;

    const-string v0, "{{{down_x}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->h:Ljava/lang/String;

    const-string v0, "{{{down_y}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->i:Ljava/lang/String;

    const-string v0, "{{{up_x}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->j:Ljava/lang/String;

    const-string v0, "{{{up_y}}}"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/r0;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/vungle/ads/internal/model/m0;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "advertisement"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    new-instance p1, Lcom/vungle/ads/internal/n0;

    new-instance p2, Lcom/vungle/ads/internal/o0;

    const/high16 v0, -0x80000000

    invoke-direct {p2, v0, v0}, Lcom/vungle/ads/internal/o0;-><init>(II)V

    new-instance v1, Lcom/vungle/ads/internal/o0;

    invoke-direct {v1, v0, v0}, Lcom/vungle/ads/internal/o0;-><init>(II)V

    invoke-direct {p1, p2, v1}, Lcom/vungle/ads/internal/n0;-><init>(Lcom/vungle/ads/internal/o0;Lcom/vungle/ads/internal/o0;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)V
    .locals 11

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->x()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-eqz v0, :cond_9

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    goto/16 :goto_6

    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    new-instance v1, Lcom/vungle/ads/internal/o0;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    float-to-int p1, p1

    invoke-direct {v1, v2, p1}, Lcom/vungle/ads/internal/o0;-><init>(II)V

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/n0;->b(Lcom/vungle/ads/internal/o0;)V

    iget-object p1, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/n0;->c()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    const/4 v0, 0x0

    const/4 v1, 0x6

    const-string v2, "video.clickCoordinates"

    invoke-static {p1, v2, v0, v1}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto/16 :goto_5

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->d()I

    move-result v0

    if-nez v0, :cond_3

    new-instance v0, Lcom/vungle/ads/internal/p0;

    iget-object v1, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/p0;-><init>(Landroid/content/Context;)V

    iget-object v0, v0, Lcom/vungle/ads/internal/p0;->b:Landroid/util/DisplayMetrics;

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    goto :goto_0

    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/util/c0;->a(Landroid/content/Context;I)I

    move-result v0

    :goto_0
    iget-object v1, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/m0;->a()I

    move-result v1

    if-nez v1, :cond_4

    new-instance v1, Lcom/vungle/ads/internal/p0;

    iget-object v2, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/vungle/ads/internal/p0;-><init>(Landroid/content/Context;)V

    iget-object v1, v1, Lcom/vungle/ads/internal/p0;->b:Landroid/util/DisplayMetrics;

    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    goto :goto_1

    :cond_4
    iget-object v2, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-static {v2, v1}, Lcom/vungle/ads/internal/util/c0;->a(Landroid/content/Context;I)I

    move-result v1

    :goto_1
    iget-object v2, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/model/m0;->d()I

    move-result v2

    if-nez v2, :cond_5

    new-instance v2, Lcom/vungle/ads/internal/p0;

    iget-object v3, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/vungle/ads/internal/p0;-><init>(Landroid/content/Context;)V

    iget-object v2, v2, Lcom/vungle/ads/internal/p0;->b:Landroid/util/DisplayMetrics;

    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    goto :goto_2

    :cond_5
    iget-object v3, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-static {v3, v2}, Lcom/vungle/ads/internal/util/c0;->a(Landroid/content/Context;I)I

    move-result v2

    :goto_2
    iget-object v3, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v3}, Lcom/vungle/ads/internal/model/m0;->a()I

    move-result v3

    if-nez v3, :cond_6

    new-instance v3, Lcom/vungle/ads/internal/p0;

    iget-object v4, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-direct {v3, v4}, Lcom/vungle/ads/internal/p0;-><init>(Landroid/content/Context;)V

    iget-object v3, v3, Lcom/vungle/ads/internal/p0;->b:Landroid/util/DisplayMetrics;

    iget v3, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    goto :goto_3

    :cond_6
    iget-object v4, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    invoke-static {v4, v3}, Lcom/vungle/ads/internal/util/c0;->a(Landroid/content/Context;I)I

    move-result v3

    :goto_3
    iget-object v4, p0, Lcom/vungle/ads/internal/r0;->a:Landroid/content/Context;

    sget-object v5, LOM0;->a:LOM0;

    new-instance v6, Lcom/vungle/ads/internal/q0;

    invoke-direct {v6, v4}, Lcom/vungle/ads/internal/q0;-><init>(Landroid/content/Context;)V

    invoke-static {v5, v6}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v4

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v6, Lcom/vungle/ads/internal/r0;->d:Ljava/lang/String;

    const-string v7, "MACRO_REQ_WIDTH"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    const-string v7, "compile(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    const-string v9, "input"

    invoke-static {v5, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "replacement"

    invoke-static {v8, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v8}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "replaceAll(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->e:Ljava/lang/String;

    const-string v10, "MACRO_REQ_HEIGHT"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->f:Ljava/lang/String;

    const-string v10, "MACRO_WIDTH"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->g:Ljava/lang/String;

    const-string v10, "MACRO_HEIGHT"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->h:Ljava/lang/String;

    const-string v10, "MACRO_DOWN_X"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    invoke-virtual {v10}, Lcom/vungle/ads/internal/n0;->a()Lcom/vungle/ads/internal/o0;

    move-result-object v10

    invoke-virtual {v10}, Lcom/vungle/ads/internal/o0;->a()I

    move-result v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->i:Ljava/lang/String;

    const-string v10, "MACRO_DOWN_Y"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    invoke-virtual {v10}, Lcom/vungle/ads/internal/n0;->a()Lcom/vungle/ads/internal/o0;

    move-result-object v10

    invoke-virtual {v10}, Lcom/vungle/ads/internal/o0;->b()I

    move-result v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->j:Ljava/lang/String;

    const-string v10, "MACRO_UP_X"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    invoke-virtual {v10}, Lcom/vungle/ads/internal/n0;->b()Lcom/vungle/ads/internal/o0;

    move-result-object v10

    invoke-virtual {v10}, Lcom/vungle/ads/internal/o0;->a()I

    move-result v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/vungle/ads/internal/r0;->k:Ljava/lang/String;

    const-string v10, "MACRO_UP_Y"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    invoke-virtual {v7}, Lcom/vungle/ads/internal/n0;->b()Lcom/vungle/ads/internal/o0;

    move-result-object v7

    invoke-virtual {v7}, Lcom/vungle/ads/internal/o0;->b()I

    move-result v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5, v7}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v6, v5}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    const-string v5, "coordinate"

    invoke-virtual {v6, v5}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v5

    invoke-virtual {v5}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v5

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/vungle/ads/internal/network/r;

    invoke-static {v6, v5}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    goto/16 :goto_4

    :cond_7
    :goto_5
    new-instance p1, Lcom/vungle/ads/TpatError;

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMPTY_TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    const-string v1, "Empty urls for tpat: video.clickCoordinates"

    invoke-direct {p1, v0, v1}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/r0;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->q()Lcom/vungle/ads/internal/util/u;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p1

    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    :cond_8
    :goto_6
    return-void

    :cond_9
    iget-object v0, p0, Lcom/vungle/ads/internal/r0;->c:Lcom/vungle/ads/internal/n0;

    new-instance v1, Lcom/vungle/ads/internal/o0;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    float-to-int p1, p1

    invoke-direct {v1, v2, p1}, Lcom/vungle/ads/internal/o0;-><init>(II)V

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/n0;->a(Lcom/vungle/ads/internal/o0;)V

    return-void
.end method
