.class public final Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;
.super Lcom/marsounjan/icmp4a/Icmp$Error;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/marsounjan/icmp4a/Icmp$Error;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProtocolException"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;",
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
.method public constructor <init>(Ljava/lang/String;Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/marsounjan/icmp4a/Icmp$Error;-><init>(I)V

    iput-object p1, p0, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;->b:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;->b:Ljava/lang/Throwable;

    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;->a:Ljava/lang/String;

    return-object v0
.end method
