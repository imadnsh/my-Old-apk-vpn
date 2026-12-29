.class public final LqV1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    iput-wide p1, p0, LqV1;->i:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    new-instance v0, LJV;

    iget-wide v1, p0, LqV1;->i:J

    invoke-direct {v0, v1, v2}, LJV;-><init>(J)V

    return-object v0
.end method
