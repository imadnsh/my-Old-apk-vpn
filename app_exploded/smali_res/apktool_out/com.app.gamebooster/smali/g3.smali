.class public final Lg3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    iput p3, p0, Lg3;->i:I

    iput-object p1, p0, Lg3;->j:Ljava/lang/Object;

    iput p2, p0, Lg3;->k:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lg3;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljb0;

    iget-object v0, p0, Lg3;->j:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget v1, p0, Lg3;->k:I

    invoke-virtual {p1, v1}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    return-object p1

    :pswitch_0
    check-cast p1, Ldo1;

    iget-object v0, p0, Lg3;->j:Ljava/lang/Object;

    check-cast v0, Leo1;

    iget v1, p0, Lg3;->k:I

    neg-int v1, v1

    const/4 v2, 0x0

    invoke-static {p1, v0, v2, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Ldo1;

    iget-object v0, p0, Lg3;->j:Ljava/lang/Object;

    check-cast v0, Leo1;

    iget v1, p0, Lg3;->k:I

    neg-int v1, v1

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
