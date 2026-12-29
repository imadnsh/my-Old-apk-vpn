.class public final Lio2;
.super Llo2;
.source "SourceFile"


# instance fields
.field public final synthetic i:I

.field public final j:I


# direct methods
.method public constructor <init>(LwB1;Ljava/lang/reflect/Method;II)V
    .locals 0

    iput p4, p0, Lio2;->i:I

    packed-switch p4, :pswitch_data_0

    .line 1
    const-string p4, "mixed"

    invoke-direct {p0, p1, p4, p2}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    .line 2
    iput p3, p0, Lio2;->j:I

    return-void

    .line 3
    :pswitch_0
    const-string p4, "number"

    invoke-direct {p0, p1, p4, p2}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    .line 4
    iput p3, p0, Lio2;->j:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LxB1;Ljava/lang/reflect/Method;III)V
    .locals 0

    iput p5, p0, Lio2;->i:I

    packed-switch p5, :pswitch_data_0

    .line 5
    const-string p5, "mixed"

    invoke-direct {p0, p1, p5, p2, p3}, Llo2;-><init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V

    .line 6
    iput p4, p0, Lio2;->j:I

    return-void

    .line 7
    :pswitch_0
    const-string p5, "number"

    invoke-direct {p0, p1, p5, p2, p3}, Llo2;-><init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V

    .line 8
    iput p4, p0, Lio2;->j:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lio2;->i:I

    packed-switch v0, :pswitch_data_0

    if-nez p2, :cond_0

    iget p1, p0, Lio2;->j:I

    goto :goto_0

    :cond_0
    check-cast p2, Ljava/lang/Double;

    invoke-virtual {p2}, Ljava/lang/Double;->intValue()I

    move-result p1

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    if-nez p2, :cond_1

    iget p1, p0, Lio2;->j:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-static {p2, p1}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p1

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
