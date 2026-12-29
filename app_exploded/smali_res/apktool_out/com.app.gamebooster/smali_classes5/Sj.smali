.class public final synthetic LSj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;IJLjava/lang/Object;)V
    .locals 0

    iput p4, p0, LSj;->a:I

    iput-object p7, p0, LSj;->e:Ljava/lang/Object;

    iput-object p3, p0, LSj;->b:Ljava/lang/String;

    iput-wide p1, p0, LSj;->c:J

    iput-wide p5, p0, LSj;->d:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget v0, p0, LSj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LSj;->e:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Len2;

    iget-object v2, p0, LSj;->b:Ljava/lang/String;

    iget-wide v3, p0, LSj;->c:J

    iget-wide v5, p0, LSj;->d:J

    invoke-interface/range {v1 .. v6}, Len2;->onVideoDecoderInitialized(Ljava/lang/String;JJ)V

    return-void

    :pswitch_0
    iget-object v0, p0, LSj;->e:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LVj;

    iget-object v2, p0, LSj;->b:Ljava/lang/String;

    iget-wide v3, p0, LSj;->c:J

    iget-wide v5, p0, LSj;->d:J

    invoke-interface/range {v1 .. v6}, LVj;->onAudioDecoderInitialized(Ljava/lang/String;JJ)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
