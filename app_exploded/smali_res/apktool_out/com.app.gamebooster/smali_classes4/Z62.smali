.class public final LZ62;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LE31;

.field public final b:LE31;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LE31;

    invoke-direct {v0}, LE31;-><init>()V

    iput-object v0, p0, LZ62;->a:LE31;

    new-instance v0, LE31;

    invoke-direct {v0}, LE31;-><init>()V

    iput-object v0, p0, LZ62;->b:LE31;

    return-void
.end method
