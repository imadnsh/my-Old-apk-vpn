.class public final synthetic LI32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljd;


# direct methods
.method public synthetic constructor <init>(ILjd;)V
    .locals 0

    iput p1, p0, LI32;->a:I

    iput-object p2, p0, LI32;->b:Ljd;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LI32;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LI32;->b:Ljd;

    const/4 v1, 0x0

    iput-boolean v1, v0, Ljd;->f:Z

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LI32;->b:Ljd;

    const/4 v1, 0x0

    iput-boolean v1, v0, Ljd;->f:Z

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
