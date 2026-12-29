.class public final Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;
.super Lcom/marsounjan/icmp4a/Icmp$Error;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/marsounjan/icmp4a/Icmp$Error;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SocketException"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;",
        "Lcom/marsounjan/icmp4a/Icmp$Error;",
        "icmp4a_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/marsounjan/icmp4a/Icmp$Error;-><init>(I)V

    .line 2
    iput-object p1, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->a:Ljava/lang/String;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->b:Ljava/lang/Throwable;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/system/ErrnoException;)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lcom/marsounjan/icmp4a/Icmp$Error;-><init>(I)V

    .line 5
    iput-object p1, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->b:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->b:Ljava/lang/Throwable;

    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;->a:Ljava/lang/String;

    return-object v0
.end method
