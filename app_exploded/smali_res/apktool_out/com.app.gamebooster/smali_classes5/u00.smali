.class public final Lu00;
.super LVj1;
.source "SourceFile"


# instance fields
.field public final synthetic h:I


# direct methods
.method public constructor <init>(Ls11;LRc0;I)V
    .locals 0

    iput p3, p0, Lu00;->h:I

    packed-switch p3, :pswitch_data_0

    const-string p3, "module"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "fqName"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LVj1;-><init>(Ls11;LRc0;)V

    return-void

    :pswitch_0
    invoke-direct {p0, p1, p2}, LVj1;-><init>(Ls11;LRc0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final bridge synthetic y()LaZ0;
    .locals 1

    iget v0, p0, Lu00;->h:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LZY0;->b:LZY0;

    return-object v0

    :pswitch_0
    sget-object v0, LZY0;->b:LZY0;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
