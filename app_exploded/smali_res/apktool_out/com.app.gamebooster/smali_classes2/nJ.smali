.class public final synthetic LnJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(IILandroid/graphics/Bitmap;)V
    .locals 0

    iput p2, p0, LnJ;->a:I

    iput-object p3, p0, LnJ;->b:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LnJ;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LnJ;->b:Landroid/graphics/Bitmap;

    invoke-static {v0, p1, p2}, LrJ;->f(Landroid/graphics/Bitmap;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LnJ;->b:Landroid/graphics/Bitmap;

    invoke-static {v0, p1, p2}, LrJ;->f(Landroid/graphics/Bitmap;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
