.class public final LFv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIo0;


# instance fields
.field public final a:LEo0;

.field public b:LK22;

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LEo0;Lnm0;)V
    .locals 1

    const-string v0, "_pushRegistrator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFv1;->a:LEo0;

    sget-object p1, LK22;->NO_PERMISSION:LK22;

    iput-object p1, p0, LFv1;->b:LK22;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LEv1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LEv1;

    iget v1, v0, LEv1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LEv1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LEv1;

    invoke-direct {v0, p0, p1}, LEv1;-><init>(LFv1;LyF;)V

    :goto_0
    iget-object p1, v0, LEv1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LEv1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LEv1;->f:LFv1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lmm0;->OK:Lmm0;

    sget-object v2, LDv1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v2, p1

    const/4 v2, 0x0

    if-eq p1, v3, :cond_9

    const/4 v4, 0x2

    if-eq p1, v4, :cond_8

    iput-object p0, v0, LEv1;->f:LFv1;

    iput v3, v0, LEv1;->i:I

    iget-object p1, p0, LFv1;->a:LEo0;

    invoke-interface {p1, v0}, LEo0;->b(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    check-cast p1, LDo0;

    iget-object v1, p1, LDo0;->b:LK22;

    invoke-virtual {v1}, LK22;->b()I

    move-result v2

    sget-object v3, LK22;->SUBSCRIBED:LK22;

    invoke-virtual {v3}, LK22;->b()I

    move-result v4

    if-ne v2, v4, :cond_4

    iput-object v1, v0, LFv1;->b:LK22;

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, LK22;->b()I

    move-result v2

    invoke-virtual {v3}, LK22;->b()I

    move-result v3

    const/4 v4, -0x6

    if-ge v2, v3, :cond_6

    iget-object v2, v0, LFv1;->c:Ljava/lang/String;

    if-nez v2, :cond_7

    iget-object v2, v0, LFv1;->b:LK22;

    sget-object v3, LK22;->NO_PERMISSION:LK22;

    if-eq v2, v3, :cond_5

    invoke-virtual {v2}, LK22;->b()I

    move-result v2

    if-ge v2, v4, :cond_7

    :cond_5
    iput-object v1, v0, LFv1;->b:LK22;

    goto :goto_2

    :cond_6
    iget-object v2, v0, LFv1;->b:LK22;

    invoke-virtual {v2}, LK22;->b()I

    move-result v2

    if-ge v2, v4, :cond_7

    iput-object v1, v0, LFv1;->b:LK22;

    :cond_7
    :goto_2
    iget-object p1, p1, LDo0;->a:Ljava/lang/String;

    iput-object p1, v0, LFv1;->c:Ljava/lang/String;

    goto :goto_4

    :cond_8
    const-string p1, "The included Jetpack/AndroidX Library is too old or incomplete."

    invoke-static {p1, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, LK22;->OUTDATED_JETPACK_LIBRARY:LK22;

    iput-object p1, p0, LFv1;->b:LK22;

    goto :goto_3

    :cond_9
    const-string p1, "Could not find the Jetpack/AndroidX. Please make sure it has been correctly added to your project."

    invoke-static {p1, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, LK22;->MISSING_JETPACK_LIBRARY:LK22;

    iput-object p1, p0, LFv1;->b:LK22;

    :goto_3
    move-object v0, p0

    :goto_4
    new-instance p1, LGv1;

    iget-object v1, v0, LFv1;->c:Ljava/lang/String;

    iget-object v0, v0, LFv1;->b:LK22;

    invoke-direct {p1, v1, v0}, LGv1;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method
