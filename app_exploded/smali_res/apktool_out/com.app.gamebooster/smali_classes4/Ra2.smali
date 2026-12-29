.class public final synthetic LRa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/LongSupplier;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LC;


# direct methods
.method public synthetic constructor <init>(LC;I)V
    .locals 0

    iput p2, p0, LRa2;->a:I

    iput-object p1, p0, LRa2;->b:LC;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getAsLong()J
    .locals 4

    iget v0, p0, LRa2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRa2;->b:LC;

    invoke-interface {v0}, LC;->nextLong()J

    move-result-wide v0

    const/16 v2, 0x20

    ushr-long/2addr v0, v2

    :goto_0
    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    return-wide v0

    :pswitch_0
    iget-object v0, p0, LRa2;->b:LC;

    const/4 v1, 0x4

    invoke-interface {v0, v1}, LC;->F(I)J

    move-result-wide v0

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
