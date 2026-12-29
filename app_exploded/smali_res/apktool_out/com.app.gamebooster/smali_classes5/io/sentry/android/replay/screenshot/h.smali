.class public final Lio/sentry/android/replay/screenshot/h;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LMR;


# direct methods
.method public synthetic constructor <init>(LMR;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/screenshot/h;->i:I

    iput-object p1, p0, Lio/sentry/android/replay/screenshot/h;->j:LMR;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lio/sentry/android/replay/screenshot/h;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Landroid/graphics/Canvas;

    iget-object v1, p0, Lio/sentry/android/replay/screenshot/h;->j:LMR;

    iget-object v1, v1, LMR;->g:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-direct {v0, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    return-object v0

    :pswitch_0
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iget-object v1, p0, Lio/sentry/android/replay/screenshot/h;->j:LMR;

    iget-object v1, v1, LMR;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/y;

    iget v2, v1, Lio/sentry/android/replay/y;->c:F

    iget v1, v1, Lio/sentry/android/replay/y;->d:F

    invoke-virtual {v0, v2, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
