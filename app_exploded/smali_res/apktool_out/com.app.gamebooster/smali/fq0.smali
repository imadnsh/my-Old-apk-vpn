.class public final enum Lfq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic c:[Lfq0;

.field public static final synthetic d:Lv10;


# instance fields
.field public final a:B

.field public final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lfq0;

    const/4 v1, 0x0

    const-string v2, "No route to destination"

    const-string v3, "NO_ROUTE_TO_DESTINATION"

    invoke-direct {v0, v3, v1, v1, v2}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v1, Lfq0;

    const/4 v2, 0x1

    const-string v3, "Administratively prohibited"

    const-string v4, "COMMUNICATION_PROHIBITED"

    invoke-direct {v1, v4, v2, v2, v3}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v2, Lfq0;

    const/4 v3, 0x2

    const-string v4, "Beyond scope of source address"

    const-string v5, "BEYOND_ADDRESS_SCOPE"

    invoke-direct {v2, v5, v3, v3, v4}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v3, Lfq0;

    const/4 v4, 0x3

    const-string v5, "Address unreachable"

    const-string v6, "ADDRESS_UNREACHABLE"

    invoke-direct {v3, v6, v4, v4, v5}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v4, Lfq0;

    const/4 v5, 0x4

    const-string v6, "Port unreachable"

    const-string v7, "PORT_UNREACHABLE"

    invoke-direct {v4, v7, v5, v5, v6}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v5, Lfq0;

    const/4 v6, 0x5

    const-string v7, "Source address failed ingress policy"

    const-string v8, "SOURCE_ADDRESS_FAILED_INGRESS_POLICY"

    invoke-direct {v5, v8, v6, v6, v7}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v6, Lfq0;

    const/4 v7, 0x6

    const-string v8, "Route to destination rejected"

    const-string v9, "ROUTE_TO_DESTINATION_REJECTED"

    invoke-direct {v6, v9, v7, v7, v8}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v7, Lfq0;

    const/4 v8, 0x7

    const-string v9, "Routing header error"

    const-string v10, "SOURCE_ROUTING_HEADER_ERROR"

    invoke-direct {v7, v10, v8, v8, v9}, Lfq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    filled-new-array/range {v0 .. v7}, [Lfq0;

    move-result-object v0

    sput-object v0, Lfq0;->c:[Lfq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lfq0;->d:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IBLjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Lfq0;->a:B

    iput-object p4, p0, Lfq0;->b:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lfq0;
    .locals 1

    const-class v0, Lfq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lfq0;

    return-object p0
.end method

.method public static values()[Lfq0;
    .locals 1

    sget-object v0, Lfq0;->c:[Lfq0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lfq0;

    return-object v0
.end method
