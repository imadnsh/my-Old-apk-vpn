.class public final synthetic LTa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/LongSupplier;


# instance fields
.field public final synthetic a:LC;

.field public final synthetic b:Ljava/lang/Long;


# direct methods
.method public synthetic constructor <init>(LC;Ljava/lang/Long;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa2;->a:LC;

    iput-object p2, p0, LTa2;->b:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final getAsLong()J
    .locals 4

    iget-object v0, p0, LTa2;->a:LC;

    invoke-interface {v0}, LC;->nextLong()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    iget-object v2, p0, LTa2;->b:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    rem-long/2addr v0, v2

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    return-wide v0
.end method
