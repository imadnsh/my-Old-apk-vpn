.class public final LUc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final a:I

.field public final b:LAN;


# direct methods
.method public constructor <init>(ILAN;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LUc;->a:I

    iput-object p2, p0, LUc;->b:LAN;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    iget-object v0, p0, LUc;->b:LAN;

    invoke-virtual {v0}, LAN;->close()V

    return-void
.end method
