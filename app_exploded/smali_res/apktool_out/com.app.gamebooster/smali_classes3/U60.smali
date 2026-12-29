.class public final LU60;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNH1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LU60;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;LBg1;)Z
    .locals 0

    iget p2, p0, LU60;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, Landroid/graphics/drawable/Drawable;

    :goto_0
    const/4 p1, 0x1

    return p1

    :pswitch_0
    check-cast p1, Landroid/graphics/Bitmap;

    goto :goto_0

    :pswitch_1
    check-cast p1, Ljava/io/File;

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;IILBg1;)LJH1;
    .locals 0

    iget p2, p0, LU60;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_0

    new-instance p2, Lug0;

    const/4 p3, 0x1

    invoke-direct {p2, p3, p1}, Lug0;-><init>(ILandroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    return-object p2

    :pswitch_0
    check-cast p1, Landroid/graphics/Bitmap;

    new-instance p2, Lzc;

    const/4 p3, 0x3

    invoke-direct {p2, p1, p3}, Lzc;-><init>(Ljava/lang/Object;I)V

    return-object p2

    :pswitch_1
    check-cast p1, Ljava/io/File;

    new-instance p2, Lzc;

    invoke-direct {p2, p1}, Lzc;-><init>(Ljava/io/File;)V

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
