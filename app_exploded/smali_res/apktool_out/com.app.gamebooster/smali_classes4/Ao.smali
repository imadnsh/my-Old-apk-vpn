.class public final LAo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNH1;


# instance fields
.field public final synthetic a:I

.field public final b:LJo;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LAo;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LU81;

    const/16 v1, 0xd

    .line 3
    invoke-direct {v0, v1}, LU81;-><init>(I)V

    .line 4
    iput-object v0, p0, LAo;->b:LJo;

    return-void
.end method

.method public constructor <init>(LJo;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LAo;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LAo;->b:LJo;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;LBg1;)Z
    .locals 0

    iget p2, p0, LAo;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, LDZ1;

    :goto_0
    const/4 p1, 0x1

    return p1

    :pswitch_0
    invoke-static {p1}, LP2;->v(Ljava/lang/Object;)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;IILBg1;)LJH1;
    .locals 1

    iget v0, p0, LAo;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LDZ1;

    invoke-virtual {p1}, LDZ1;->b()Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object p2, p0, LAo;->b:LJo;

    invoke-static {p2, p1}, LKo;->b(LJo;Landroid/graphics/Bitmap;)LKo;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1}, LP2;->d(Ljava/lang/Object;)Landroid/graphics/ImageDecoder$Source;

    move-result-object p1

    invoke-virtual {p0, p1, p2, p3, p4}, LAo;->c(Landroid/graphics/ImageDecoder$Source;IILBg1;)LKo;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public c(Landroid/graphics/ImageDecoder$Source;IILBg1;)LKo;
    .locals 3

    new-instance v0, LmP;

    invoke-direct {v0, p2, p3, p4}, LmP;-><init>(IILBg1;)V

    invoke-static {p1, v0}, LP2;->b(Landroid/graphics/ImageDecoder$Source;LmP;)Landroid/graphics/Bitmap;

    move-result-object p1

    const/4 p4, 0x2

    const-string v0, "BitmapImageDecoder"

    invoke-static {v0, p4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p4

    if-eqz p4, :cond_0

    new-instance p4, Ljava/lang/StringBuilder;

    const-string v1, "Decoded ["

    invoke-direct {p4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "x"

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] for ["

    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "]"

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    new-instance p2, LKo;

    iget-object p3, p0, LAo;->b:LJo;

    check-cast p3, LU81;

    invoke-direct {p2, p3, p1}, LKo;-><init>(LJo;Landroid/graphics/Bitmap;)V

    return-object p2
.end method
