.class public final synthetic LSa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/LongSupplier;


# instance fields
.field public final synthetic a:LC;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Long;


# direct methods
.method public synthetic constructor <init>(LC;ILjava/lang/Long;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSa2;->a:LC;

    iput p2, p0, LSa2;->b:I

    iput-object p3, p0, LSa2;->c:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final getAsLong()J
    .locals 4

    iget-object v0, p0, LSa2;->a:LC;

    iget v1, p0, LSa2;->b:I

    invoke-interface {v0, v1}, LC;->F(I)J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    iget-object v2, p0, LSa2;->c:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    rem-long/2addr v0, v2

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    return-wide v0
.end method
