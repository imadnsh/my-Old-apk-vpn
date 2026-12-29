.class public final synthetic LOD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LVD1;


# direct methods
.method public synthetic constructor <init>(LVD1;I)V
    .locals 0

    iput p2, p0, LOD1;->a:I

    iput-object p1, p0, LOD1;->b:LVD1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LOD1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LOD1;->b:LVD1;

    invoke-virtual {v0}, LVD1;->E()V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LOD1;->b:LVD1;

    invoke-virtual {v0}, LVD1;->E()V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
