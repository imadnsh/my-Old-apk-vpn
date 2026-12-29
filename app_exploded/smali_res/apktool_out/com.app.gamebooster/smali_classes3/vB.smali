.class public final synthetic LvB;
.super LP5;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    iput p7, p0, LvB;->a:I

    move-object p7, p4

    move-object p4, p3

    move p3, p6

    move-object p6, p7

    move-object p7, p5

    move-object p5, p2

    move p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p7}, LP5;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LvB;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ltm2;

    iget-wide v0, p1, Ltm2;->a:J

    check-cast p2, LyF;

    iget-object p1, p0, LP5;->receiver:Ljava/lang/Object;

    check-cast p1, LcO1;

    iget-object p2, p1, LcO1;->w:Lv71;

    invoke-virtual {p2}, Lv71;->c()LSG;

    move-result-object p2

    new-instance v2, LZN1;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v0, v1, v3}, LZN1;-><init>(LcO1;JLyF;)V

    const/4 p1, 0x3

    invoke-static {p2, v3, v3, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    iget-object v0, p0, LP5;->receiver:Ljava/lang/Object;

    check-cast v0, LwB;

    invoke-virtual {v0, p1, p2}, LwB;->a(LXB;I)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
