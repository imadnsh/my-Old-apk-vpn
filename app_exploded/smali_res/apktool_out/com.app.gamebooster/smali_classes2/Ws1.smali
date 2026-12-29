.class public final LWs1;
.super LKc0;
.source "SourceFile"


# instance fields
.field public final synthetic b:Lbt1;


# direct methods
.method public constructor <init>(Lbt1;LVO1;)V
    .locals 0

    iput-object p1, p0, LWs1;->b:Lbt1;

    invoke-direct {p0, p2}, LKc0;-><init>(LVO1;)V

    return-void
.end method


# virtual methods
.method public final k()J
    .locals 2

    iget-object v0, p0, LWs1;->b:Lbt1;

    iget-wide v0, v0, Lbt1;->B:J

    return-wide v0
.end method
