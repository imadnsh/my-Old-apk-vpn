.class public final Le82;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final g:LPH1;


# instance fields
.field public final a:LKl1;

.field public final b:LKl1;

.field public final c:LLl1;

.field public d:LiE1;

.field public e:J

.field public final f:LOl1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LNQ1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LNQ1;-><init>(I)V

    new-instance v1, LT72;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, LT72;-><init>(I)V

    invoke-static {v0, v1}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v0

    sput-object v0, Le82;->g:LPH1;

    return-void
.end method

.method public constructor <init>(LFg1;F)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LKl1;

    invoke-direct {v0, p2}, LKl1;-><init>(F)V

    iput-object v0, p0, Le82;->a:LKl1;

    new-instance p2, LKl1;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, LKl1;-><init>(F)V

    iput-object p2, p0, Le82;->b:LKl1;

    new-instance p2, LLl1;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, LLl1;-><init>(I)V

    iput-object p2, p0, Le82;->c:LLl1;

    sget-object p2, LiE1;->e:LiE1;

    iput-object p2, p0, Le82;->d:LiE1;

    sget-wide v0, Lv92;->b:J

    iput-wide v0, p0, Le82;->e:J

    sget-object p2, LU81;->l:LU81;

    new-instance v0, LOl1;

    invoke-direct {v0, p1, p2}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v0, p0, Le82;->f:LOl1;

    return-void
.end method


# virtual methods
.method public final a(LFg1;LiE1;II)V
    .locals 8

    sub-int/2addr p4, p3

    int-to-float p4, p4

    iget-object v0, p0, Le82;->b:LKl1;

    invoke-virtual {v0, p4}, LKl1;->i(F)V

    iget v0, p2, LiE1;->a:F

    iget v1, p2, LiE1;->b:F

    iget-object v2, p0, Le82;->d:LiE1;

    iget v3, v2, LiE1;->a:F

    cmpg-float v3, v0, v3

    iget-object v4, p0, Le82;->a:LKl1;

    const/4 v5, 0x0

    if-nez v3, :cond_0

    iget v2, v2, LiE1;->b:F

    cmpg-float v2, v1, v2

    if-nez v2, :cond_0

    goto :goto_4

    :cond_0
    sget-object v2, LFg1;->a:LFg1;

    if-ne p1, v2, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_2

    move v0, v1

    :cond_2
    if-eqz p1, :cond_3

    iget p1, p2, LiE1;->d:F

    goto :goto_1

    :cond_3
    iget p1, p2, LiE1;->c:F

    :goto_1
    invoke-virtual {v4}, LKl1;->h()F

    move-result v1

    int-to-float v2, p3

    add-float v3, v1, v2

    cmpl-float v6, p1, v3

    if-lez v6, :cond_4

    :goto_2
    sub-float/2addr p1, v3

    goto :goto_3

    :cond_4
    cmpg-float v6, v0, v1

    if-gez v6, :cond_5

    sub-float v7, p1, v0

    cmpl-float v7, v7, v2

    if-lez v7, :cond_5

    goto :goto_2

    :cond_5
    if-gez v6, :cond_6

    sub-float/2addr p1, v0

    cmpg-float p1, p1, v2

    if-gtz p1, :cond_6

    sub-float p1, v0, v1

    goto :goto_3

    :cond_6
    move p1, v5

    :goto_3
    invoke-virtual {v4}, LKl1;->h()F

    move-result v0

    add-float/2addr v0, p1

    invoke-virtual {v4, v0}, LKl1;->i(F)V

    iput-object p2, p0, Le82;->d:LiE1;

    :goto_4
    invoke-virtual {v4}, LKl1;->h()F

    move-result p1

    invoke-static {p1, v5, p4}, Lfk0;->q(FFF)F

    move-result p1

    invoke-virtual {v4, p1}, LKl1;->i(F)V

    iget-object p1, p0, Le82;->c:LLl1;

    invoke-virtual {p1, p3}, LLl1;->i(I)V

    return-void
.end method
