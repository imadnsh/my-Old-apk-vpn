.class public final LfO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXN0;


# instance fields
.field public final a:LHN0;


# direct methods
.method public constructor <init>(LHN0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LfO0;->a:LHN0;

    return-void
.end method


# virtual methods
.method public final getLifecycle()LHN0;
    .locals 1

    iget-object v0, p0, LfO0;->a:LHN0;

    return-object v0
.end method
