.class public final enum LtC0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LtC0;

.field public static final enum b:LtC0;

.field public static final enum c:LtC0;

.field public static final enum d:LtC0;

.field public static final enum e:LtC0;

.field public static final enum f:LtC0;

.field public static final enum g:LtC0;

.field public static final enum h:LtC0;

.field public static final enum i:LtC0;

.field public static final enum j:LtC0;

.field public static final synthetic k:[LtC0;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    new-instance v0, LtC0;

    const-string v1, "BEGIN_ARRAY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LtC0;->a:LtC0;

    new-instance v1, LtC0;

    const-string v2, "END_ARRAY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LtC0;->b:LtC0;

    new-instance v2, LtC0;

    const-string v3, "BEGIN_OBJECT"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LtC0;->c:LtC0;

    new-instance v3, LtC0;

    const-string v4, "END_OBJECT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LtC0;->d:LtC0;

    new-instance v4, LtC0;

    const-string v5, "NAME"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LtC0;->e:LtC0;

    new-instance v5, LtC0;

    const-string v6, "STRING"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LtC0;->f:LtC0;

    new-instance v6, LtC0;

    const-string v7, "NUMBER"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LtC0;->g:LtC0;

    new-instance v7, LtC0;

    const-string v8, "BOOLEAN"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v7, LtC0;->h:LtC0;

    new-instance v8, LtC0;

    const-string v9, "NULL"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v8, LtC0;->i:LtC0;

    new-instance v9, LtC0;

    const-string v10, "END_DOCUMENT"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v9, LtC0;->j:LtC0;

    filled-new-array/range {v0 .. v9}, [LtC0;

    move-result-object v0

    sput-object v0, LtC0;->k:[LtC0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LtC0;
    .locals 1

    const-class v0, LtC0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LtC0;

    return-object p0
.end method

.method public static values()[LtC0;
    .locals 1

    sget-object v0, LtC0;->k:[LtC0;

    invoke-virtual {v0}, [LtC0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LtC0;

    return-object v0
.end method
