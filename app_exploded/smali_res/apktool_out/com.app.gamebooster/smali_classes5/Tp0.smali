.class public final enum LTp0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic c:[LTp0;

.field public static final synthetic d:Lv10;


# instance fields
.field public final a:B

.field public final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    new-instance v0, LTp0;

    const/4 v1, 0x0

    const-string v2, "Destination Net Unreachable"

    const-string v3, "NETWORK_UNREACHABLE"

    invoke-direct {v0, v3, v1, v1, v2}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v1, LTp0;

    const/4 v2, 0x1

    const-string v3, "Destination Host Unreachable"

    const-string v4, "HOST_UNREACHABLE"

    invoke-direct {v1, v4, v2, v2, v3}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v2, LTp0;

    const/4 v3, 0x2

    const-string v4, "Destination Protocol Unreachable"

    const-string v5, "PROTOCOL_UNREACHABLE"

    invoke-direct {v2, v5, v3, v3, v4}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v3, LTp0;

    const/4 v4, 0x3

    const-string v5, "Destination Port Unreachable"

    const-string v6, "PORT_UNREACHABLE"

    invoke-direct {v3, v6, v4, v4, v5}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v4, LTp0;

    const/4 v5, 0x4

    const-string v6, "Frag needed and DF set"

    const-string v7, "FRAGMENTATION_NEEDED"

    invoke-direct {v4, v7, v5, v5, v6}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v5, LTp0;

    const-string v6, "Destination network unknown"

    const-string v7, "DEST_NET_UNKNOWN"

    const/4 v8, 0x5

    const/4 v9, 0x6

    invoke-direct {v5, v7, v8, v9, v6}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v6, LTp0;

    const-string v7, "Destination host unknown"

    const-string v8, "DEST_HOST_UNKNOWN"

    const/4 v10, 0x7

    invoke-direct {v6, v8, v9, v10, v7}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v7, LTp0;

    const-string v8, "Source host isolated"

    const-string v9, "SOURCE_HOST_ISOLATED"

    const/16 v11, 0x8

    invoke-direct {v7, v9, v10, v11, v8}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v8, LTp0;

    const-string v9, "Destination network is administratively prohibited"

    const-string v10, "DEST_NETWORK_ADMIN_PROHIBITED"

    const/16 v12, 0x9

    invoke-direct {v8, v10, v11, v12, v9}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v9, LTp0;

    const-string v10, "Destination host is administratively prohibited"

    const-string v11, "DEST_HOST_ADMIN_PROHIBITED"

    const/16 v13, 0xa

    invoke-direct {v9, v11, v12, v13, v10}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v10, LTp0;

    const-string v11, "Network is unreachable for Type Of Service"

    const-string v12, "NETWORK_UNREACHABLE_FOR_TOS"

    const/16 v14, 0xb

    invoke-direct {v10, v12, v13, v14, v11}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v11, LTp0;

    const-string v12, "Host is unreachable for Type Of Service"

    const-string v13, "HOST_UNREACHABLE_FOR_TOS"

    const/16 v15, 0xc

    invoke-direct {v11, v13, v14, v15, v12}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v12, LTp0;

    const-string v13, "Communication administratively prohibited (administrative filtering prevents packet from being forwarded)"

    const-string v14, "COMM_ADMIN_PROHIBITED"

    move-object/from16 v16, v0

    const/16 v0, 0xd

    invoke-direct {v12, v14, v15, v0, v13}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v13, LTp0;

    const-string v14, "Host precedence violation (indicates the requested precedence is not permitted for the combination of host or network and port)"

    const-string v15, "HOST_PRECEDENCE_VIOLATION"

    move-object/from16 v17, v1

    const/16 v1, 0xe

    invoke-direct {v13, v15, v0, v1, v14}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v14, LTp0;

    const/16 v0, 0xf

    const-string v15, "Precedence cutoff in effect (precedence of datagram is below the level set by the network administrators)"

    move-object/from16 v18, v2

    const-string v2, "PRECEDENCE_CUTOFF"

    invoke-direct {v14, v2, v1, v0, v15}, LTp0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    move-object/from16 v0, v16

    move-object/from16 v1, v17

    move-object/from16 v2, v18

    filled-new-array/range {v0 .. v14}, [LTp0;

    move-result-object v0

    sput-object v0, LTp0;->c:[LTp0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LTp0;->d:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IBLjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, LTp0;->a:B

    iput-object p4, p0, LTp0;->b:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LTp0;
    .locals 1

    const-class v0, LTp0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LTp0;

    return-object p0
.end method

.method public static values()[LTp0;
    .locals 1

    sget-object v0, LTp0;->c:[LTp0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LTp0;

    return-object v0
.end method
