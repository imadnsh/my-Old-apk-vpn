.class public final Llf0;
.super Ljava/lang/Object;

# interfaces
.implements LHe0;


# static fields
.field public static final b:Llf0;

.field public static final c:Llf0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Llf0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llf0;-><init>(I)V

    sput-object v0, Llf0;->b:Llf0;

    new-instance v0, Llf0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Llf0;-><init>(I)V

    sput-object v0, Llf0;->c:Llf0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Llf0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Llf0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/view/View;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Ljava/lang/Float;

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LcT0;->o:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LcT0;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result p3

    goto :goto_0

    :cond_0
    const/high16 p3, 0x7fc00000    # Float.NaN

    :goto_0
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-static {p1, p2, p3}, LGa2;->m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Landroid/view/View;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Ljava/lang/Float;

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LDp;->g:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p3, :cond_1

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p3

    new-instance v0, LhN0;

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p3, v1}, LhN0;-><init>(FLiN0;)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    check-cast p2, LDp;

    invoke-static {p1, p2, v0}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Landroid/view/View;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Ljava/lang/Integer;

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LcT0;->a:LwN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LwN;->C(I)LcT0;

    move-result-object p2

    invoke-static {p1, p2, p3}, LGa2;->j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    const/4 p1, 0x0

    return-object p1

    :pswitch_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
