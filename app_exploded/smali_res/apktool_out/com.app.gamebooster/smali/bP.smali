.class public final synthetic LbP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Class;

.field public final synthetic c:LMJ;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;LMJ;I)V
    .locals 0

    iput p3, p0, LbP;->a:I

    iput-object p1, p0, LbP;->b:Ljava/lang/Class;

    iput-object p2, p0, LbP;->c:LMJ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LbP;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LbP;->b:Ljava/lang/Class;

    iget-object v1, p0, LbP;->c:LMJ;

    invoke-static {v0, v1}, LgP;->e(Ljava/lang/Class;LMJ;)LqY0;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LbP;->b:Ljava/lang/Class;

    iget-object v1, p0, LbP;->c:LMJ;

    invoke-static {v0, v1}, LgP;->e(Ljava/lang/Class;LMJ;)LqY0;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LbP;->b:Ljava/lang/Class;

    iget-object v1, p0, LbP;->c:LMJ;

    invoke-static {v0, v1}, LgP;->e(Ljava/lang/Class;LMJ;)LqY0;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
