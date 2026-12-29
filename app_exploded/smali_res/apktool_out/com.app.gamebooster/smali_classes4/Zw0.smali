.class public final synthetic LZw0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Leo1;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Leo1;III)V
    .locals 0

    iput p4, p0, LZw0;->a:I

    iput-object p1, p0, LZw0;->b:Leo1;

    iput p2, p0, LZw0;->c:I

    iput p3, p0, LZw0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LZw0;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LZw0;->d:I

    check-cast p1, Ldo1;

    iget-object v1, p0, LZw0;->b:Leo1;

    iget v2, p0, LZw0;->c:I

    invoke-static {p1, v1, v2, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget v0, p0, LZw0;->d:I

    check-cast p1, Ldo1;

    iget-object v1, p0, LZw0;->b:Leo1;

    iget v2, p0, LZw0;->c:I

    invoke-static {p1, v1, v2, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
