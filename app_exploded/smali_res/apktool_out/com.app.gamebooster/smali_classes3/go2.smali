.class public final Lgo2;
.super Llo2;
.source "SourceFile"


# instance fields
.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V
    .locals 0

    .line 1
    iput p4, p0, Lgo2;->i:I

    invoke-direct {p0, p1, p2, p3}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    return-void
.end method

.method public synthetic constructor <init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;II)V
    .locals 0

    .line 2
    iput p5, p0, Lgo2;->i:I

    invoke-direct {p0, p1, p2, p3, p4}, Llo2;-><init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lgo2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, Ljava/lang/String;

    return-object p2

    :pswitch_0
    check-cast p2, Lcom/facebook/react/bridge/ReadableMap;

    return-object p2

    :pswitch_1
    instance-of p1, p2, Lcom/facebook/react/bridge/Dynamic;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    move-object p2, p1

    :goto_0
    return-object p2

    :pswitch_2
    if-eqz p2, :cond_2

    instance-of p1, p2, Ljava/lang/Double;

    if-eqz p1, :cond_1

    check-cast p2, Ljava/lang/Double;

    invoke-virtual {p2}, Ljava/lang/Double;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object p1, p2

    check-cast p1, Ljava/lang/Integer;

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_3
    if-eqz p2, :cond_3

    invoke-static {p2, p1}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    return-object p1

    :pswitch_4
    if-eqz p2, :cond_5

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_3

    :cond_4
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_3

    :cond_5
    const/4 p1, 0x0

    :goto_3
    return-object p1

    :pswitch_5
    check-cast p2, Lcom/facebook/react/bridge/ReadableArray;

    return-object p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
