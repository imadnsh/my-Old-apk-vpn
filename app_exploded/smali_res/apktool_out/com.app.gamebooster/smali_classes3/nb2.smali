.class public final Lnb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/util/ArrayList;

.field public final synthetic k:Leo1;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;Leo1;I)V
    .locals 0

    iput p3, p0, Lnb2;->i:I

    iput-object p1, p0, Lnb2;->j:Ljava/util/ArrayList;

    iput-object p2, p0, Lnb2;->k:Leo1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lnb2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ldo1;

    iget-object v0, p0, Lnb2;->j:Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Leo1;

    invoke-static {p1, v2, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Leo1;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Leo1;

    iget v3, v3, Leo1;->b:I

    const/4 v4, 0x0

    invoke-virtual {p1, v2, v1, v3, v4}, Ldo1;->k(Leo1;IIF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Leo1;

    iget v0, v0, Leo1;->b:I

    iget-object v2, p0, Lnb2;->k:Leo1;

    iget v3, v2, Leo1;->b:I

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr v0, v3

    invoke-virtual {p1, v2, v1, v0, v4}, Ldo1;->k(Leo1;IIF)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ldo1;

    iget-object v0, p0, Lnb2;->j:Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Leo1;

    invoke-static {p1, v2, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Leo1;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Leo1;

    iget v3, v3, Leo1;->a:I

    const/4 v4, 0x0

    invoke-virtual {p1, v2, v3, v1, v4}, Ldo1;->k(Leo1;IIF)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Leo1;

    iget v0, v0, Leo1;->a:I

    iget-object v2, p0, Lnb2;->k:Leo1;

    iget v3, v2, Leo1;->a:I

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr v0, v3

    invoke-virtual {p1, v2, v0, v1, v4}, Ldo1;->k(Leo1;IIF)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
