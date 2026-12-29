.class public final LuW;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ILyF;I)V
    .locals 0

    iput p3, p0, LuW;->f:I

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LuW;->f:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LDr1;

    check-cast p2, Lsd1;

    iget-wide p1, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance p1, LuW;

    const/4 p2, 0x3

    const/4 v0, 0x2

    invoke-direct {p1, p2, p3, v0}, LuW;-><init>(ILyF;I)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    :pswitch_0
    check-cast p1, LSG;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    check-cast p3, LyF;

    new-instance p1, LuW;

    const/4 p2, 0x3

    const/4 v0, 0x1

    invoke-direct {p1, p2, p3, v0}, LuW;-><init>(ILyF;I)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    :pswitch_1
    check-cast p1, LSG;

    check-cast p2, Lsd1;

    iget-wide p1, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance p1, LuW;

    const/4 p2, 0x3

    const/4 v0, 0x0

    invoke-direct {p1, p2, p3, v0}, LuW;-><init>(ILyF;I)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LuW;->f:I

    sget-object v1, LTi2;->a:LTi2;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v1

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v1

    :pswitch_1
    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
