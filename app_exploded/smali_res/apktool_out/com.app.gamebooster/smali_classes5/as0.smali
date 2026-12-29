.class public final Las0;
.super LR0;
.source "SourceFile"


# static fields
.field public static final a:Las0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-boolean v0, LZ0;->GENERATE_CANCELLATION_CAUSES:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Las0;

    invoke-direct {v0}, Las0;-><init>()V

    :goto_0
    sput-object v0, Las0;->a:Las0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LZ0;->cancel(Z)Z

    return-void
.end method
