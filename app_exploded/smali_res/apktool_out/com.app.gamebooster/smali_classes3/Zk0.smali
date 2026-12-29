.class public final LZk0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:[Lal0;


# direct methods
.method public synthetic constructor <init>([Lal0;I)V
    .locals 0

    iput p2, p0, LZk0;->i:I

    iput-object p1, p0, LZk0;->j:[Lal0;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LZk0;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ldo1;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    const/4 v0, 0x0

    iget-object v1, p0, LZk0;->j:[Lal0;

    invoke-static {p1, v0, v1, p2}, LR81;->h(Ldo1;Z[Lal0;F)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Ldo1;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    const/4 v0, 0x1

    iget-object v1, p0, LZk0;->j:[Lal0;

    invoke-static {p1, v0, v1, p2}, LR81;->h(Ldo1;Z[Lal0;F)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
