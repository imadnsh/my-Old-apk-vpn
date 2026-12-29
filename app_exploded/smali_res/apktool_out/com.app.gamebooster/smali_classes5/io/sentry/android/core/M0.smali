.class public final synthetic Lio/sentry/android/core/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/android/core/M0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 3

    iget v0, p0, Lio/sentry/android/core/M0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/io/File;

    check-cast p2, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    move-result-wide v0

    invoke-virtual {p2}, Ljava/io/File;->lastModified()J

    move-result-wide p1

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    return p1

    :pswitch_0
    check-cast p1, Lio/sentry/android/core/anr/a;

    check-cast p2, Lio/sentry/android/core/anr/a;

    iget v0, p1, Lio/sentry/android/core/anr/a;->f:I

    int-to-float v0, v0

    iget v1, p1, Lio/sentry/android/core/anr/a;->b:F

    const/high16 v2, 0x3f800000    # 1.0f

    add-float/2addr v1, v2

    mul-float/2addr v1, v0

    iget p1, p1, Lio/sentry/android/core/anr/a;->a:I

    int-to-float p1, p1

    mul-float/2addr v1, p1

    iget p1, p2, Lio/sentry/android/core/anr/a;->f:I

    int-to-float p1, p1

    iget v0, p2, Lio/sentry/android/core/anr/a;->b:F

    add-float/2addr v0, v2

    mul-float/2addr v0, p1

    iget p1, p2, Lio/sentry/android/core/anr/a;->a:I

    int-to-float p1, p1

    mul-float/2addr v0, p1

    invoke-static {v1, v0}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    return p1

    :pswitch_1
    check-cast p1, Lio/sentry/p0;

    check-cast p2, Lio/sentry/p0;

    if-ne p1, p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v0

    invoke-interface {p2}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/sentry/b2;->a(Lio/sentry/b2;)I

    move-result v0

    if-eqz v0, :cond_1

    move p1, v0

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object p1

    iget-object p1, p1, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {p1}, Lio/sentry/j3;->a()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object p2

    iget-object p2, p2, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {p2}, Lio/sentry/j3;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    :goto_0
    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
