.class public final LKo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJH1;
.implements LMv0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LJo;Landroid/graphics/Bitmap;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LKo;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "Bitmap must not be null"

    invoke-static {p2, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LKo;->b:Ljava/lang/Object;

    .line 3
    const-string p2, "BitmapPool must not be null"

    invoke-static {p1, p2}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LKo;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;LJH1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LKo;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    const-string v0, "Argument must not be null"

    invoke-static {p1, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, LKo;->b:Ljava/lang/Object;

    .line 7
    invoke-static {p2, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iput-object p2, p0, LKo;->c:Ljava/lang/Object;

    return-void
.end method

.method public static b(LJo;Landroid/graphics/Bitmap;)LKo;
    .locals 1

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, LKo;

    invoke-direct {v0, p0, p1}, LKo;-><init>(LJo;Landroid/graphics/Bitmap;)V

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    iget v0, p0, LKo;->a:I

    packed-switch v0, :pswitch_data_0

    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    return-object v0

    :pswitch_0
    const-class v0, Landroid/graphics/Bitmap;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final get()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LKo;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    iget-object v1, p0, LKo;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Resources;

    iget-object v2, p0, LKo;->c:Ljava/lang/Object;

    check-cast v2, LJH1;

    invoke-interface {v2}, LJH1;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LKo;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getSize()I
    .locals 1

    iget v0, p0, LKo;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKo;->c:Ljava/lang/Object;

    check-cast v0, LJH1;

    invoke-interface {v0}, LJH1;->getSize()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LKo;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-static {v0}, Lfl2;->c(Landroid/graphics/Bitmap;)I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final initialize()V
    .locals 2

    iget v0, p0, LKo;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKo;->c:Ljava/lang/Object;

    check-cast v0, LJH1;

    instance-of v1, v0, LMv0;

    if-eqz v1, :cond_0

    check-cast v0, LMv0;

    invoke-interface {v0}, LMv0;->initialize()V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LKo;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final recycle()V
    .locals 2

    iget v0, p0, LKo;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKo;->c:Ljava/lang/Object;

    check-cast v0, LJH1;

    invoke-interface {v0}, LJH1;->recycle()V

    return-void

    :pswitch_0
    iget-object v0, p0, LKo;->c:Ljava/lang/Object;

    check-cast v0, LJo;

    iget-object v1, p0, LKo;->b:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-interface {v0, v1}, LJo;->b(Landroid/graphics/Bitmap;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
