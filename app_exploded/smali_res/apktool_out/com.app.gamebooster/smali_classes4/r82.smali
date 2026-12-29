.class public final Lr82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lwd1;


# instance fields
.field public final synthetic a:Lq82;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lq82;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr82;->a:Lq82;

    iput-boolean p2, p0, Lr82;->b:Z

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-object v0, p0, Lr82;->a:Lq82;

    iget-boolean v1, p0, Lr82;->b:Z

    invoke-virtual {v0, v1}, Lq82;->l(Z)J

    move-result-wide v0

    return-wide v0
.end method
