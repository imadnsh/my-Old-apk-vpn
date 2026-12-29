.class public final Lcx0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/Object;

.field public final c:Loi;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Loi;

    invoke-direct {v0}, Loi;-><init>()V

    iput-object v0, p0, Lcx0;->c:Loi;

    return-void
.end method
