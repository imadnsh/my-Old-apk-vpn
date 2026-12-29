.class public final LVP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LVP;->a:I

    iput-object p1, p0, LVP;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LVP;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lzz;

    iget-wide v0, p1, Lzz;->a:J

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p3, p1, 0x11

    const/16 v0, 0x10

    const/4 v1, 0x1

    if-eq p3, v0, :cond_0

    move p3, v1

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    and-int/2addr p1, v1

    check-cast p2, LfC;

    invoke-virtual {p2, p1, p3}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, LY81;->j:LY81;

    iget-object p3, p0, LVP;->b:Ljava/lang/Object;

    check-cast p3, Landroid/app/RemoteAction;

    invoke-virtual {p3}, Landroid/app/RemoteAction;->getIcon()Landroid/graphics/drawable/Icon;

    move-result-object p3

    const/16 v0, 0x30

    invoke-virtual {p1, p3, p2, v0}, LY81;->e(Landroid/graphics/drawable/Icon;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lzz;

    iget-wide v0, p1, Lzz;->a:J

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p3, p1, 0x11

    const/16 v0, 0x10

    const/4 v1, 0x1

    if-eq p3, v0, :cond_2

    move p3, v1

    goto :goto_2

    :cond_2
    const/4 p3, 0x0

    :goto_2
    and-int/2addr p1, v1

    check-cast p2, LfC;

    invoke-virtual {p2, p1, p3}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LY81;->j:LY81;

    iget-object p3, p0, LVP;->b:Ljava/lang/Object;

    check-cast p3, Landroid/graphics/drawable/Drawable;

    const/16 v0, 0x30

    invoke-virtual {p1, p3, p2, v0}, LY81;->c(Landroid/graphics/drawable/Drawable;LXB;I)V

    goto :goto_3

    :cond_3
    invoke-virtual {p2}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Lzz;

    iget-wide v0, p1, Lzz;->a:J

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p3, p1, 0x6

    if-nez p3, :cond_5

    move-object p3, p2

    check-cast p3, LfC;

    invoke-virtual {p3, v0, v1}, LfC;->e(J)Z

    move-result p3

    if-eqz p3, :cond_4

    const/4 p3, 0x4

    goto :goto_4

    :cond_4
    const/4 p3, 0x2

    :goto_4
    or-int/2addr p1, p3

    :cond_5
    and-int/lit8 p3, p1, 0x13

    const/16 v2, 0x12

    if-eq p3, v2, :cond_6

    const/4 p3, 0x1

    goto :goto_5

    :cond_6
    const/4 p3, 0x0

    :goto_5
    and-int/lit8 v2, p1, 0x1

    check-cast p2, LfC;

    invoke-virtual {p2, v2, p3}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_7

    iget-object p3, p0, LVP;->b:Ljava/lang/Object;

    check-cast p3, La72;

    check-cast p3, Ll72;

    iget p3, p3, Ll72;->c:I

    shl-int/lit8 p1, p1, 0x3

    and-int/lit8 p1, p1, 0x70

    invoke-static {p3, v0, v1, p2, p1}, LWP;->b(IJLXB;I)V

    goto :goto_6

    :cond_7
    invoke-virtual {p2}, LfC;->R()V

    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
